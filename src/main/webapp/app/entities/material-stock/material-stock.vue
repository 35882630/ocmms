<template>
  <main>
    <h2>{{ t$('ocmmsApp.materialStock.title') }}</h2>
    <div v-if="error" class="alert alert-danger" role="alert" data-cy="materialStockError">
      {{ error }}
      <button class="btn btn-link p-0 ms-2" type="button" @click="loadData" :disabled="isLoading">
        {{ t$('ocmmsApp.materialStock.retry') }}
      </button>
    </div>
    <div v-if="success" class="alert alert-success" role="status">{{ success }}</div>
    <div v-if="isLoading" class="alert alert-info" role="status" data-cy="materialStockLoading">
      {{ t$('ocmmsApp.materialStock.loading') }}
    </div>
    <div v-if="isBusy" class="alert alert-info" role="status" data-cy="materialStockSaving">
      {{ t$('ocmmsApp.materialStock.saving') }}
    </div>

    <section class="mb-5" aria-labelledby="stock-locations-heading">
      <h3 id="stock-locations-heading">{{ t$('ocmmsApp.materialStock.locations') }}</h3>
      <form class="row g-2 align-items-end mb-3" @submit.prevent="saveLocation">
        <div class="col-md-3">
          <label class="form-label" for="stock-location-code">{{ t$('ocmmsApp.materialStock.locationCode') }}</label>
          <input id="stock-location-code" v-model.trim="locationForm.code" class="form-control" required maxlength="100" />
        </div>
        <div class="col-md-3">
          <label class="form-label" for="stock-location-description">{{ t$('ocmmsApp.materialStock.description') }}</label>
          <input id="stock-location-description" v-model.trim="locationForm.description" class="form-control" required maxlength="255" />
        </div>
        <div class="col-md-3">
          <label class="form-label" for="stock-location-warehouse">{{ t$('ocmmsApp.materialStock.warehouse') }}</label>
          <select id="stock-location-warehouse" v-model.number="locationForm.warehouseId" class="form-select" required>
            <option :value="null" disabled>{{ t$('ocmmsApp.materialStock.selectWarehouse') }}</option>
            <option v-for="warehouse in warehouses" :key="warehouse.id" :value="warehouse.id">
              {{ warehouse.code }} — {{ warehouse.description }}
            </option>
          </select>
        </div>
        <div class="col-md-3 d-flex gap-2">
          <button class="btn btn-primary" type="submit" :disabled="isBusy || !locationForm.warehouseId">
            {{ editingLocationId ? t$('entity.action.save') : t$('ocmmsApp.materialStock.addLocation') }}
          </button>
          <button v-if="editingLocationId" class="btn btn-secondary" type="button" @click="resetLocationForm">
            {{ t$('entity.action.cancel') }}
          </button>
        </div>
      </form>
      <div class="table-responsive">
        <table class="table table-striped">
          <thead>
            <tr>
              <th>{{ t$('ocmmsApp.materialStock.locationCode') }}</th>
              <th>{{ t$('ocmmsApp.materialStock.description') }}</th>
              <th>{{ t$('ocmmsApp.materialStock.warehouse') }}</th>
              <th>{{ t$('ocmmsApp.materialStock.actions') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="location in locations" :key="location.id">
              <td>{{ location.code }}</td>
              <td>{{ location.description }}</td>
              <td>{{ warehouseLabel(location.warehouseId) }}</td>
              <td class="text-nowrap">
                <button class="btn btn-sm btn-outline-primary me-2" type="button" @click="editLocation(location)" :disabled="isBusy">
                  {{ t$('entity.action.edit') }}
                </button>
                <button class="btn btn-sm btn-outline-danger" type="button" @click="deleteLocation(location.id)" :disabled="isBusy">
                  {{ t$('entity.action.delete') }}
                </button>
              </td>
            </tr>
            <tr v-if="!isLoading && locations.length === 0">
              <td colspan="4">{{ t$('ocmmsApp.materialStock.noLocations') }}</td>
            </tr>
          </tbody>
        </table>
      </div>
    </section>

    <section class="mb-5" aria-labelledby="stock-balances-heading">
      <div class="d-flex align-items-center justify-content-between">
        <h3 id="stock-balances-heading">{{ t$('ocmmsApp.materialStock.balances') }}</h3>
        <button class="btn btn-outline-secondary" type="button" @click="loadData" :disabled="isBusy">
          {{ t$('ocmmsApp.materialStock.refresh') }}
        </button>
      </div>
      <div class="row g-2 mb-3">
        <div class="col-md-4">
          <label class="form-label" for="balance-material">{{ t$('ocmmsApp.materialStock.material') }}</label>
          <select id="balance-material" v-model="balanceMaterialId" class="form-select">
            <option value="">{{ t$('ocmmsApp.materialStock.allMaterials') }}</option>
            <option v-for="material in materials" :key="material.id" :value="String(material.id)">
              {{ material.code }} — {{ material.name }}
            </option>
          </select>
        </div>
        <div class="col-md-4">
          <label class="form-label" for="balance-location">{{ t$('ocmmsApp.materialStock.location') }}</label>
          <select id="balance-location" v-model="balanceLocationId" class="form-select">
            <option value="">{{ t$('ocmmsApp.materialStock.allLocations') }}</option>
            <option v-for="location in locations" :key="location.id" :value="String(location.id)">{{ location.code }}</option>
          </select>
        </div>
      </div>
      <div class="table-responsive">
        <table class="table table-striped">
          <thead>
            <tr>
              <th>{{ t$('ocmmsApp.materialStock.material') }}</th>
              <th>{{ t$('ocmmsApp.materialStock.location') }}</th>
              <th>{{ t$('ocmmsApp.materialStock.quantity') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="balance in filteredBalances" :key="`${balance.materialId}-${balance.locationId}`">
              <td>{{ materialLabel(balance.materialId) }}</td>
              <td>{{ locationLabel(balance.locationId) }}</td>
              <td>{{ balance.quantity }}</td>
            </tr>
            <tr v-if="!isLoading && filteredBalances.length === 0">
              <td colspan="3">{{ t$('ocmmsApp.materialStock.noBalances') }}</td>
            </tr>
          </tbody>
        </table>
      </div>
    </section>

    <section class="mb-5" aria-labelledby="stock-reconciliation-heading">
      <h3 id="stock-reconciliation-heading">{{ t$('ocmmsApp.materialStock.historyReconciliation') }}</h3>
      <p class="alert alert-warning">{{ t$('ocmmsApp.materialStock.reconciliationWarning') }}</p>
      <div class="row g-3">
        <div class="col-lg-6">
          <form class="card card-body h-100" @submit.prevent="reconcileMaterial">
            <h4>{{ t$('ocmmsApp.materialStock.unknownMaterials') }}</h4>
            <p>{{ t$('ocmmsApp.materialStock.unknownMaterialHint') }}</p>
            <label class="form-label" for="reconcile-material">{{ t$('ocmmsApp.materialStock.material') }}</label>
            <select id="reconcile-material" v-model.number="reconciliationMaterialId" class="form-select mb-2" required>
              <option :value="null" disabled>{{ t$('ocmmsApp.materialStock.selectUnknownMaterial') }}</option>
              <option v-for="material in unknownMaterials" :key="material.id" :value="material.id">
                {{ material.code }} — {{ material.name }}
              </option>
            </select>
            <label class="form-label" for="reconcile-material-quantity">{{ t$('ocmmsApp.materialStock.verifiedQuantity') }}</label>
            <input
              id="reconcile-material-quantity"
              v-model="reconciliationMaterialQuantity"
              class="form-control mb-3"
              type="text"
              inputmode="decimal"
              maxlength="22"
              pattern="^[0-9]{1,19}(?:\.[0-9]{1,2})?$"
              required
            />
            <div class="form-text">{{ t$('ocmmsApp.materialStock.quantityFormatHint') }}</div>
            <button class="btn btn-primary align-self-start" type="submit" :disabled="isBusy || unknownMaterials.length === 0">
              {{ t$('ocmmsApp.materialStock.reconcileHistory') }}
            </button>
          </form>
        </div>
        <div class="col-lg-6">
          <form class="card card-body h-100" @submit.prevent="reconcileProcurement">
            <h4>{{ t$('ocmmsApp.materialStock.unknownProcurements') }}</h4>
            <p>{{ t$('ocmmsApp.materialStock.unknownProcurementHint') }}</p>
            <label class="form-label" for="reconcile-procurement">{{ t$('ocmmsApp.materialStock.procurement') }}</label>
            <select id="reconcile-procurement" v-model.number="reconciliationProcurementId" class="form-select mb-2" required>
              <option :value="null" disabled>{{ t$('ocmmsApp.materialStock.selectUnknownProcurement') }}</option>
              <option v-for="procurement in unknownProcurements" :key="procurement.id" :value="procurement.id">
                {{ procurement.purchaseOrder || procurement.requisition || procurement.id }}
                — {{ procurement.materialInventory?.code }} {{ procurement.materialInventory?.name }}
              </option>
            </select>
            <label class="form-label" for="reconcile-procurement-quantity">{{ t$('ocmmsApp.materialStock.verifiedQuantity') }}</label>
            <input
              id="reconcile-procurement-quantity"
              v-model="reconciliationProcurementQuantity"
              class="form-control mb-3"
              type="text"
              inputmode="decimal"
              maxlength="22"
              pattern="^[0-9]{1,19}(?:\.[0-9]{1,2})?$"
              required
            />
            <div class="form-text">{{ t$('ocmmsApp.materialStock.quantityFormatHint') }}</div>
            <button class="btn btn-primary align-self-start" type="submit" :disabled="isBusy || unknownProcurements.length === 0">
              {{ t$('ocmmsApp.materialStock.reconcileHistory') }}
            </button>
          </form>
        </div>
      </div>
    </section>

    <section aria-labelledby="stock-documents-heading">
      <h3 id="stock-documents-heading">{{ t$('ocmmsApp.materialStock.documents') }}</h3>
      <form class="card card-body mb-4" @submit.prevent="saveDocument">
        <div class="row g-2 align-items-end mb-3">
          <div class="col-md-4">
            <label class="form-label" for="stock-document-kind">{{ t$('ocmmsApp.materialStock.kindLabel') }}</label>
            <select id="stock-document-kind" v-model="documentForm.kind" class="form-select" :disabled="!!editingDocumentId">
              <option v-for="kind in documentKinds" :key="kind" :value="kind">{{ t$(`ocmmsApp.materialStock.kind.${kind}`) }}</option>
            </select>
          </div>
          <div class="col-md-8">
            <span v-if="editingDocumentId">{{ t$('ocmmsApp.materialStock.editingDocument', { id: editingDocumentId }) }}</span>
          </div>
        </div>
        <div v-if="documentForm.kind === 'COUNT'" class="alert alert-info" role="note" data-cy="countWorkflowInstructions">
          <p>{{ t$('ocmmsApp.materialStock.countWorkflowIntro') }}</p>
          <p class="mb-0">{{ t$('ocmmsApp.materialStock.countWorkflowEdit') }}</p>
        </div>
        <div v-for="(line, index) in documentForm.lines" :key="index" class="row g-2 align-items-end mb-3" data-cy="stockDocumentLine">
          <div class="col-md-3">
            <label class="form-label" :for="`stock-line-material-${index}`">{{ t$('ocmmsApp.materialStock.material') }}</label>
            <select :id="`stock-line-material-${index}`" v-model.number="line.materialId" class="form-select" required>
              <option :value="null" disabled>{{ t$('ocmmsApp.materialStock.selectMaterial') }}</option>
              <option v-for="material in materials" :key="material.id" :value="material.id">
                {{ material.code }} — {{ material.name }}
              </option>
            </select>
          </div>
          <div class="col-md-3">
            <label class="form-label" :for="`stock-line-location-${index}`">{{ t$('ocmmsApp.materialStock.location') }}</label>
            <select :id="`stock-line-location-${index}`" v-model.number="line.locationId" class="form-select" required>
              <option :value="null" disabled>{{ t$('ocmmsApp.materialStock.selectLocation') }}</option>
              <option v-for="location in locations" :key="location.id" :value="location.id">{{ location.code }}</option>
            </select>
          </div>
          <div class="col-md-2">
            <label class="form-label" :for="`stock-line-quantity-${index}`">{{ t$('ocmmsApp.materialStock.quantity') }}</label>
            <input
              :id="`stock-line-quantity-${index}`"
              v-model="line.quantity"
              class="form-control"
              type="text"
              inputmode="decimal"
              maxlength="22"
              pattern="^[0-9]{1,19}(?:\.[0-9]{1,2})?$"
              required
            />
            <div class="form-text">{{ t$('ocmmsApp.materialStock.quantityFormatHint') }}</div>
          </div>
          <div v-if="documentForm.kind === 'RECEIPT'" class="col-md-2">
            <label class="form-label" :for="`stock-line-procurement-${index}`">{{ t$('ocmmsApp.materialStock.procurement') }}</label>
            <select :id="`stock-line-procurement-${index}`" v-model="line.procurementId" class="form-select">
              <option :value="null">{{ t$('ocmmsApp.materialStock.none') }}</option>
              <option v-for="procurement in procurements" :key="procurement.id" :value="procurement.id">
                {{ procurement.purchaseOrder || procurement.requisition || procurement.id }}
              </option>
            </select>
          </div>
          <div v-if="documentForm.kind === 'COUNT' && line.snapshotQuantity != null" class="col-md-2">
            <label class="form-label">{{ t$('ocmmsApp.materialStock.snapshotQuantity') }}</label>
            <output class="form-control">{{ line.snapshotQuantity }}</output>
          </div>
          <div class="col-md-2">
            <button
              class="btn btn-outline-danger"
              type="button"
              @click="removeDocumentLine(index)"
              :disabled="documentForm.lines.length < 2"
            >
              {{ t$('ocmmsApp.materialStock.removeLine') }}
            </button>
          </div>
        </div>
        <div v-if="documentError" class="alert alert-warning" role="alert">{{ documentError }}</div>
        <div class="d-flex gap-2">
          <button class="btn btn-outline-primary" type="button" @click="addDocumentLine">
            {{ t$('ocmmsApp.materialStock.addLine') }}
          </button>
          <button class="btn btn-primary" type="submit" :disabled="isBusy">
            {{ editingDocumentId ? t$('entity.action.save') : t$('ocmmsApp.materialStock.createDraft') }}
          </button>
          <button v-if="editingDocumentId" class="btn btn-secondary" type="button" @click="resetDocumentForm">
            {{ t$('entity.action.cancel') }}
          </button>
        </div>
      </form>
      <div class="table-responsive">
        <table class="table table-striped">
          <thead>
            <tr>
              <th>{{ t$('global.field.id') }}</th>
              <th>{{ t$('ocmmsApp.materialStock.kindLabel') }}</th>
              <th>{{ t$('ocmmsApp.materialStock.statusLabel') }}</th>
              <th>{{ t$('ocmmsApp.materialStock.reversalOf') }}</th>
              <th>{{ t$('ocmmsApp.materialStock.lines') }}</th>
              <th>{{ t$('ocmmsApp.materialStock.actions') }}</th>
            </tr>
          </thead>
          <tbody>
            <tr v-for="document in documents" :key="document.id">
              <td>{{ document.id }}</td>
              <td>{{ t$(`ocmmsApp.materialStock.kind.${document.originalDocumentId != null ? 'REVERSAL' : document.kind}`) }}</td>
              <td>{{ t$(`ocmmsApp.materialStock.status.${document.status}`) }}</td>
              <td>
                {{ document.originalDocumentId != null ? t$('ocmmsApp.materialStock.reverses', { id: document.originalDocumentId }) : '—' }}
              </td>
              <td>
                <ul class="mb-0">
                  <li v-for="(line, index) in document.lines" :key="index">
                    {{ materialLabel(line.materialId) }} / {{ locationLabel(line.locationId) }}: {{ line.quantity }}
                    <span v-if="line.postedDelta != null"> ({{ t$('ocmmsApp.materialStock.postedDelta') }}: {{ line.postedDelta }}) </span>
                    <span v-if="document.kind === 'COUNT' && line.snapshotQuantity != null">
                      ({{ t$('ocmmsApp.materialStock.snapshotQuantity') }}: {{ line.snapshotQuantity }})
                    </span>
                  </li>
                </ul>
              </td>
              <td class="text-nowrap">
                <template v-if="document.status === 'DRAFT' && document.kind !== 'REVERSAL' && document.originalDocumentId == null">
                  <button class="btn btn-sm btn-outline-primary me-1" type="button" @click="editDocument(document)" :disabled="isBusy">
                    {{ t$('entity.action.edit') }}
                  </button>
                  <button class="btn btn-sm btn-primary me-1" type="button" @click="postDocument(document.id)" :disabled="isBusy">
                    {{ t$('ocmmsApp.materialStock.post') }}
                  </button>
                  <button class="btn btn-sm btn-outline-danger me-1" type="button" @click="deleteDocument(document.id)" :disabled="isBusy">
                    {{ t$('entity.action.delete') }}
                  </button>
                </template>
                <button
                  v-if="document.status === 'POSTED' && document.kind !== 'REVERSAL' && document.originalDocumentId == null"
                  class="btn btn-sm btn-outline-warning"
                  type="button"
                  @click="reverseDocument(document.id)"
                  :disabled="isBusy"
                >
                  {{ t$('ocmmsApp.materialStock.reverse') }}
                </button>
              </td>
            </tr>
            <tr v-if="!isLoading && documents.length === 0">
              <td colspan="6">{{ t$('ocmmsApp.materialStock.noDocuments') }}</td>
            </tr>
          </tbody>
        </table>
      </div>
    </section>
  </main>
</template>

<script lang="ts" src="./material-stock.component.ts"></script>
