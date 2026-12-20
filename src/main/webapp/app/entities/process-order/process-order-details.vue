<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="processOrder">
        <h2 class="jh-entity-heading" data-cy="processOrderDetailsHeading">
          <span>{{ t$('ocmmsApp.processOrder.detail.title') }}</span> {{ processOrder.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.processOrder') }}</span>
          </dt>
          <dd>
            <span>{{ processOrder.processOrder }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.recipeGroup') }}</span>
          </dt>
          <dd>
            <span>{{ processOrder.recipeGroup }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.recipeGroupDesc') }}</span>
          </dt>
          <dd>
            <span>{{ processOrder.recipeGroupDesc }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.productMaterial') }}</span>
          </dt>
          <dd>
            <span>{{ processOrder.productMaterial }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.productMaterialDesc') }}</span>
          </dt>
          <dd>
            <span>{{ processOrder.productMaterialDesc }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.productBatch') }}</span>
          </dt>
          <dd>
            <span>{{ processOrder.productBatch }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.grade') }}</span>
          </dt>
          <dd>
            <span>{{ processOrder.grade }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.color') }}</span>
          </dt>
          <dd>
            <span>{{ processOrder.color }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.mrpController') }}</span>
          </dt>
          <dd>
            <span>{{ processOrder.mrpController }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.quantity') }}</span>
          </dt>
          <dd>
            <span>{{ processOrder.quantity }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.trademark') }}</span>
          </dt>
          <dd>
            <span>{{ processOrder.trademark }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.memo') }}</span>
          </dt>
          <dd>
            <span>{{ processOrder.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ processOrder.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="processOrder.createdDate">{{ formatDateLong(processOrder.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ processOrder.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="processOrder.lastModifiedDate">{{ formatDateLong(processOrder.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.unitOfMeasure') }}</span>
          </dt>
          <dd>
            <div v-if="processOrder.unitOfMeasure">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: processOrder.unitOfMeasure.id } }">{{
                processOrder.unitOfMeasure.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.customer') }}</span>
          </dt>
          <dd>
            <div v-if="processOrder.customer">
              <router-link :to="{ name: 'OrganizationView', params: { organizationId: processOrder.customer.id } }">{{
                processOrder.customer.orgName
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.processOrder.productLabelTemplate') }}</span>
          </dt>
          <dd>
            <div v-if="processOrder.productLabelTemplate">
              <router-link
                :to="{ name: 'ProductLabelTemplateView', params: { productLabelTemplateId: processOrder.productLabelTemplate.id } }"
                >{{ processOrder.productLabelTemplate.code }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="processOrder.id"
          :to="{ name: 'ProcessOrderEdit', params: { processOrderId: processOrder.id } }"
          custom
          v-slot="{ navigate }"
        >
          <button @click="navigate" class="btn btn-primary">
            <font-awesome-icon icon="pencil-alt"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.edit') }}</span>
          </button>
        </router-link>
      </div>
    </div>
  </div>
</template>

<script lang="ts" src="./process-order-details.component.ts"></script>
