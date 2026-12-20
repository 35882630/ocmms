<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <form name="editForm" novalidate @submit.prevent="save()">
        <h2 id="ocmmsApp.dashboardCarousel.home.createOrEditLabel" data-cy="DashboardCarouselCreateUpdateHeading">
          {{ t$('ocmmsApp.dashboardCarousel.home.createOrEditLabel') }}
        </h2>
        <div>
          <div class="mb-3" v-if="dashboardCarousel.id">
            <label for="id">{{ t$('global.field.id') }}</label>
            <input type="text" class="form-control" id="id" name="id" v-model="dashboardCarousel.id" readonly />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-carousel-intervalSeconds">{{
              t$('ocmmsApp.dashboardCarousel.intervalSeconds')
            }}</label>
            <input
              type="number"
              class="form-control"
              name="intervalSeconds"
              id="dashboard-carousel-intervalSeconds"
              data-cy="intervalSeconds"
              :class="{ valid: !v$.intervalSeconds.$invalid, invalid: v$.intervalSeconds.$invalid }"
              v-model.number="v$.intervalSeconds.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-carousel-itemOrder">{{ t$('ocmmsApp.dashboardCarousel.itemOrder') }}</label>
            <input
              type="number"
              class="form-control"
              name="itemOrder"
              id="dashboard-carousel-itemOrder"
              data-cy="itemOrder"
              :class="{ valid: !v$.itemOrder.$invalid, invalid: v$.itemOrder.$invalid }"
              v-model.number="v$.itemOrder.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-carousel-route">{{ t$('ocmmsApp.dashboardCarousel.route') }}</label>
            <input
              type="text"
              class="form-control"
              name="route"
              id="dashboard-carousel-route"
              data-cy="route"
              :class="{ valid: !v$.route.$invalid, invalid: v$.route.$invalid }"
              v-model="v$.route.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-carousel-cronExpression">{{
              t$('ocmmsApp.dashboardCarousel.cronExpression')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="cronExpression"
              id="dashboard-carousel-cronExpression"
              data-cy="cronExpression"
              :class="{ valid: !v$.cronExpression.$invalid, invalid: v$.cronExpression.$invalid }"
              v-model="v$.cronExpression.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-carousel-createdBy">{{ t$('ocmmsApp.dashboardCarousel.createdBy') }}</label>
            <input
              type="text"
              class="form-control"
              name="createdBy"
              id="dashboard-carousel-createdBy"
              data-cy="createdBy"
              :class="{ valid: !v$.createdBy.$invalid, invalid: v$.createdBy.$invalid }"
              v-model="v$.createdBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-carousel-createdDate">{{
              t$('ocmmsApp.dashboardCarousel.createdDate')
            }}</label>
            <div class="d-flex">
              <input
                id="dashboard-carousel-createdDate"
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
            <label class="form-control-label" for="dashboard-carousel-lastModifiedBy">{{
              t$('ocmmsApp.dashboardCarousel.lastModifiedBy')
            }}</label>
            <input
              type="text"
              class="form-control"
              name="lastModifiedBy"
              id="dashboard-carousel-lastModifiedBy"
              data-cy="lastModifiedBy"
              :class="{ valid: !v$.lastModifiedBy.$invalid, invalid: v$.lastModifiedBy.$invalid }"
              v-model="v$.lastModifiedBy.$model"
            />
          </div>
          <div class="mb-3">
            <label class="form-control-label" for="dashboard-carousel-lastModifiedDate">{{
              t$('ocmmsApp.dashboardCarousel.lastModifiedDate')
            }}</label>
            <div class="d-flex">
              <input
                id="dashboard-carousel-lastModifiedDate"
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
        </div>
        <div>
          <button type="button" id="cancel-save" data-cy="entityCreateCancelButton" class="btn btn-secondary" @click="previousState()">
            <font-awesome-icon icon="ban"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.cancel') }}</span>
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
<script lang="ts" src="./dashboard-carousel-update.component.ts"></script>
