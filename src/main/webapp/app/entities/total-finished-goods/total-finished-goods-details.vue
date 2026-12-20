<template>
  <div class="d-flex justify-content-center">
    <div class="col-8">
      <div v-if="totalFinishedGoods">
        <h2 class="jh-entity-heading" data-cy="totalFinishedGoodsDetailsHeading">
          <span>{{ t$('ocmmsApp.totalFinishedGoods.detail.title') }}</span> {{ totalFinishedGoods.id }}
        </h2>
        <dl class="row-md jh-entity-details">
          <dt>
            <span>{{ t$('ocmmsApp.totalFinishedGoods.dataRecordTime') }}</span>
          </dt>
          <dd>
            <span v-if="totalFinishedGoods.dataRecordTime">{{ formatDateLong(totalFinishedGoods.dataRecordTime) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.totalFinishedGoods.resultValue') }}</span>
          </dt>
          <dd>
            <span>{{ totalFinishedGoods.resultValue }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.totalFinishedGoods.memo') }}</span>
          </dt>
          <dd>
            <span>{{ totalFinishedGoods.memo }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.totalFinishedGoods.createdBy') }}</span>
          </dt>
          <dd>
            <span>{{ totalFinishedGoods.createdBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.totalFinishedGoods.createdDate') }}</span>
          </dt>
          <dd>
            <span v-if="totalFinishedGoods.createdDate">{{ formatDateLong(totalFinishedGoods.createdDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.totalFinishedGoods.lastModifiedBy') }}</span>
          </dt>
          <dd>
            <span>{{ totalFinishedGoods.lastModifiedBy }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.totalFinishedGoods.lastModifiedDate') }}</span>
          </dt>
          <dd>
            <span v-if="totalFinishedGoods.lastModifiedDate">{{ formatDateLong(totalFinishedGoods.lastModifiedDate) }}</span>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.totalFinishedGoods.uom') }}</span>
          </dt>
          <dd>
            <div v-if="totalFinishedGoods.uom">
              <router-link :to="{ name: 'UnitOfMeasureView', params: { unitOfMeasureId: totalFinishedGoods.uom.id } }">{{
                totalFinishedGoods.uom.measurement
              }}</router-link>
            </div>
          </dd>
          <dt>
            <span>{{ t$('ocmmsApp.totalFinishedGoods.dashboardSubTopic') }}</span>
          </dt>
          <dd>
            <div v-if="totalFinishedGoods.dashboardSubTopic">
              <router-link
                :to="{ name: 'DashboardSubTopicView', params: { dashboardSubTopicId: totalFinishedGoods.dashboardSubTopic.id } }"
                >{{ totalFinishedGoods.dashboardSubTopic.subTopic }}</router-link
              >
            </div>
          </dd>
        </dl>
        <button type="submit" @click.prevent="previousState()" class="btn btn-info" data-cy="entityDetailsBackButton">
          <font-awesome-icon icon="arrow-left"></font-awesome-icon>&nbsp;<span>{{ t$('entity.action.back') }}</span>
        </button>
        <router-link
          v-if="totalFinishedGoods.id"
          :to="{ name: 'TotalFinishedGoodsEdit', params: { totalFinishedGoodsId: totalFinishedGoods.id } }"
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

<script lang="ts" src="./total-finished-goods-details.component.ts"></script>
