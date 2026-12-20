<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="productItem">
        <h2 class="jh-entity-heading" data-cy="productItemDetailsHeading">
          <span>{{ t$('ocmmsApp.productItem.detail.title') }}</span> {{ productItem.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.productItem.dataRecordTime') }}</span>
          </dt>
          <dd>
            <span v-if="productItem.dataRecordTime">{{ formatDateLong(productItem.dataRecordTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productItem.resultValue') }}</span>
          </dt>
          <dd>
            <span>{{ productItem.resultValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productItem.memo') }}</span>
          </dt>
          <dd>
            <span>{{ productItem.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productItem.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ productItem.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productItem.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="productItem.createdDate">{{ formatDateLong(productItem.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productItem.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ productItem.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productItem.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="productItem.lastModifiedDate">{{ formatDateLong(productItem.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productItem.uom') }}</span>
          </dt>
          <dd>
            <div v-if="productItem.uom">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: productItem.uom.id } }">{{
                productItem.uom.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productItem.dashboardSubTopic') }}</span>
          </dt>
          <dd>
            <div v-if="productItem.dashboardSubTopic">
              <router-link :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: productItem.dashboardSubTopic.id } }">{{
                productItem.dashboardSubTopic.subTopic
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="productItem.id"
          :to="{ name: 'ProductItemEdit', params: { productItemId: productItem.id } }"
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

<script lang="ts" src="./product-item-details.component.ts"></script>
