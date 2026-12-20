<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="productGrade">
        <h2 class="jh-entity-heading" data-cy="productGradeDetailsHeading">
          <span>{{ t$('ocmmsApp.productGrade.detail.title') }}</span> {{ productGrade.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.productGrade.dataRecordTime') }}</span>
          </dt>
          <dd>
            <span v-if="productGrade.dataRecordTime">{{ formatDateLong(productGrade.dataRecordTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productGrade.resultValue') }}</span>
          </dt>
          <dd>
            <span>{{ productGrade.resultValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productGrade.memo') }}</span>
          </dt>
          <dd>
            <span>{{ productGrade.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productGrade.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ productGrade.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productGrade.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="productGrade.createdDate">{{ formatDateLong(productGrade.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productGrade.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ productGrade.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productGrade.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="productGrade.lastModifiedDate">{{ formatDateLong(productGrade.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productGrade.uom') }}</span>
          </dt>
          <dd>
            <div v-if="productGrade.uom">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: productGrade.uom.id } }">{{
                productGrade.uom.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.productGrade.dashboardSubTopic') }}</span>
          </dt>
          <dd>
            <div v-if="productGrade.dashboardSubTopic">
              <router-link :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: productGrade.dashboardSubTopic.id } }">{{
                productGrade.dashboardSubTopic.subTopic
              }}</router-link>
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="productGrade.id"
          :to="{ name: 'ProductGradeEdit', params: { productGradeId: productGrade.id } }"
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

<script lang="ts" src="./product-grade-details.component.ts"></script>
