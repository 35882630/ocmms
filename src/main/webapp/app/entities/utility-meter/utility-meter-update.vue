<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.utilityMeter.home.createOrEditLabel" data-cy="UtilityMeterCreateUpdateHeading">
          {{ t$('ocmmsApp.utilityMeter.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="utilityMeter.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="utilityMeter.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-meter-meterCode">{{ t$('ocmmsApp.utilityMeter.meterCode') }}</label>
            <input
              type="text"
              class="form-control"
              name="meterCode"
              id="utility-meter-meterCode"
              data-cy="meterCode"
              :class="{ valid: !v$.meterCode.$invalid, invalid: v$.meterCode.$invalid }"
              v-model="v$.meterCode.$model"
              required
            />
            <div v-if="v$.meterCode.$anyDirty && v$.meterCode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.meterCode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-meter-name">{{ t$('ocmmsApp.utilityMeter.name') }}</label>
            <input
              type="text"
              class="form-control"
              name="name"
              id="utility-meter-name"
              data-cy="name"
              :class="{ valid: !v$.name.$invalid, invalid: v$.name.$invalid }"
              v-model="v$.name.$model"
              required
            />
            <div v-if="v$.name.$anyDirty && v$.name.$invalid">
              <small class="form-text text-danger" v-for="error of v$.name.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-meter-utilityType">{{ t$('ocmmsApp.utilityMeter.utilityType') }}</label>
            <select
              class="form-select"
              name="utilityType"
              :class="{ valid: !v$.utilityType.$invalid, invalid: v$.utilityType.$invalid }"
              v-model="v$.utilityType.$model"
              id="utility-meter-utilityType"
              data-cy="utilityType"
              required
            >
              <option
                v-for="utilityType in utilityTypeValues"
                :key="utilityType"
                :value="utilityType"
                :label="t$('ocmmsApp.UtilityType.' + utilityType)"
              >
                {{ utilityType }}
              </option>
            </select>
            <div v-if="v$.utilityType.$anyDirty && v$.utilityType.$invalid">
              <small class="form-text text-danger" v-for="error of v$.utilityType.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-meter-serialNumber">{{ t$('ocmmsApp.utilityMeter.serialNumber') }}</label>
            <input
              type="text"
              class="form-control"
              name="serialNumber"
              id="utility-meter-serialNumber"
              data-cy="serialNumber"
              :class="{ valid: !v$.serialNumber.$invalid, invalid: v$.serialNumber.$invalid }"
              v-model="v$.serialNumber.$model"
            />
            <div v-if="v$.serialNumber.$anyDirty && v$.serialNumber.$invalid">
              <small class="form-text text-danger" v-for="error of v$.serialNumber.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-meter-readingMode">{{ t$('ocmmsApp.utilityMeter.readingMode') }}</label>
            <select
              class="form-select"
              name="readingMode"
              :class="{ valid: !v$.readingMode.$invalid, invalid: v$.readingMode.$invalid }"
              v-model="v$.readingMode.$model"
              id="utility-meter-readingMode"
              data-cy="readingMode"
              required
            >
              <option
                v-for="meterReadingMode in meterReadingModeValues"
                :key="meterReadingMode"
                :value="meterReadingMode"
                :label="t$('ocmmsApp.MeterReadingMode.' + meterReadingMode)"
              >
                {{ meterReadingMode }}
              </option>
            </select>
            <div v-if="v$.readingMode.$anyDirty && v$.readingMode.$invalid">
              <small class="form-text text-danger" v-for="error of v$.readingMode.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-meter-multiplier">{{ t$('ocmmsApp.utilityMeter.multiplier') }}</label>
            <input
              type="number"
              class="form-control"
              name="multiplier"
              id="utility-meter-multiplier"
              data-cy="multiplier"
              :class="{ valid: !v$.multiplier.$invalid, invalid: v$.multiplier.$invalid }"
              v-model.number="v$.multiplier.$model"
              required
            />
            <div v-if="v$.multiplier.$anyDirty && v$.multiplier.$invalid">
              <small class="form-text text-danger" v-for="error of v$.multiplier.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-meter-installationDate">{{
              t$('ocmmsApp.utilityMeter.installationDate')
            }}</label>
            <b-input-group class="mb-3">
              <b-input-group-prepend>
                <b-form-datepicker
                  aria-controls="utility-meter-installationDate"
                  v-model="v$.installationDate.$model"
                  name="installationDate"
                  class="form-control"
                  :locale="currentLanguage"
                  button-only
                  today-button
                  reset-button
                  close-button
                >
                </b-form-datepicker>
              </b-input-group-prepend>
              <b-form-input
                id="utility-meter-installationDate"
                data-cy="installationDate"
                type="text"
                class="form-control"
                name="installationDate"
                :class="{ valid: !v$.installationDate.$invalid, invalid: v$.installationDate.$invalid }"
                v-model="v$.installationDate.$model"
              />
            </b-input-group>
          </div>
          <div class="mb-3 form-check">
            <input
              type="checkbox"
              class="form-check-input"
              name="active"
              id="utility-meter-active"
              data-cy="active"
              :class="{ valid: !v$.active.$invalid, invalid: v$.active.$invalid }"
              v-model="v$.active.$model"
              required
            />
            <label class="form-check-label" for="utility-meter-active">{{ t$('ocmmsApp.utilityMeter.active') }}</label>
            <div v-if="v$.active.$anyDirty && v$.active.$invalid">
              <small class="form-text text-danger" v-for="error of v$.active.$errors" :key="error.$uid">{{ error.$message }}</small>
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-meter-lastReadingAt">{{ t$('ocmmsApp.utilityMeter.lastReadingAt') }}</label>
            <div class="d-flex">
              <input
                id="utility-meter-lastReadingAt"
                data-cy="lastReadingAt"
                type="datetime-local"
                class="form-control"
                name="lastReadingAt"
                :class="{ valid: !v$.lastReadingAt.$invalid, invalid: v$.lastReadingAt.$invalid }"
                :value="convertDateTimeFromServer(v$.lastReadingAt.$model)"
                @change="updateZonedDateTimeField('lastReadingAt', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-meter-createdBy">{{ t$('ocmmsApp.utilityMeter.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="utility-meter-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-meter-createdDate">{{ t$('ocmmsApp.utilityMeter.createdDate') }}</label>
            <div class="d-flex">
              <input
                id="utility-meter-createdDate"
                data-cy="createdDate"
                type="datetime-local"
                class="form-control"
                name="createdDate"
                :class="{ valid: !v$.createdDate.$invalid, invalid: v$.createdDate.$invalid }"
                :value="convertDateTimeFromServer(v$.createdDate.$model)"
                @change="updateInstantField('createdDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-meter-lastModifiedBy">{{ t$('ocmmsApp.utilityMeter.lastModifiedBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="utility-meter-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-meter-lastModifiedDate">{{
              t$('ocmmsApp.utilityMeter.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="utility-meter-lastModifiedDate"
                data-cy="lastModifiedDate"
                type="datetime-local"
                class="form-control"
                name="lastModifiedDate"
                :class="{ valid: !v$.lastModifiedDate.$invalid, invalid: v$.lastModifiedDate.$invalid }"
                :value="convertDateTimeFromServer(v$.lastModifiedDate.$model)"
                @change="updateInstantField('lastModifiedDate', $event)"
              />
            </div>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-meter">{{ t$('ocmmsApp.utilityMeter.unit') }}</label>
            <select class="form-select" id="utility-meter-unit" data-cy="unit" name="unit" v-model="utilityMeter.unit" required>
              <option v-if="!utilityMeter.unit" :value="null" selected></option>
              <option
                :value="utilityMeter.unit && unitOfMeasureOption.id === utilityMeter.unit.id ? utilityMeter.unit : unitOfMeasureOption"
                v-for="unitOfMeasureOption in unitOfMeasures"
                :key="unitOfMeasureOption.id"
              >
                {{ unitOfMeasureOption.measurement }}
              </option>
            </select>
          </div>
          <div v-if="v$.unit.$anyDirty && v$.unit.$invalid">
            <small class="form-text text-danger" v-for="error of v$.unit.$errors" :key="error.$uid">{{ error.$message }}</small>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-meter">{{ t$('ocmmsApp.utilityMeter.plantSection') }}</label>
            <select
              class="form-select"
              id="utility-meter-plantSection"
              data-cy="plantSection"
              name="plantSection"
              v-model="utilityMeter.plantSection"
            >
              <option :value="null"></option>
              <option
                :value="
                  utilityMeter.plantSection && plantSectionOption.id === utilityMeter.plantSection.id
                    ? utilityMeter.plantSection
                    : plantSectionOption
                "
                v-for="plantSectionOption in plantSections"
                :key="plantSectionOption.id"
              >
                {{ plantSectionOption.code }}
              </option>
            </select>
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="utility-meter">{{ t$('ocmmsApp.utilityMeter.functionalLocation') }}</label>
            <select
              class="form-select"
              id="utility-meter-functionalLocation"
              data-cy="functionalLocation"
              name="functionalLocation"
              v-model="utilityMeter.functionalLocation"
            >
              <option :value="null"></option>
              <option
                :value="
                  utilityMeter.functionalLocation && functionalLocationOption.id === utilityMeter.functionalLocation.id
                    ? utilityMeter.functionalLocation
                    : functionalLocationOption
                "
                v-for="functionalLocationOption in functionalLocations"
                :key="functionalLocationOption.id"
              >
                {{ functionalLocationOption.tag }}
              </option>
            </select>
          </div>
        </div>
        <div>
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-info" @click="previousState()">
            <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
          </button>
          <button
            type="submit"
            id="save-entity"
            data-cy="entityCreateSaveButton"
            :disabled="v$.$invalid || isSaving"
            class="btn btn-primary"
          >
            <font-awesome-icon icon="save"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.save') }}</span>
          </button>
        </div>
      </form>
    </div>
  </div>
</template>
<script lang="ts" src="./utility-meter-update.component.ts"></script>
