package com.ocmms.cmms.service.customer;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.apache.plc4x.java.api.PlcConnection;
import org.apache.plc4x.java.api.exceptions.PlcConnectionException;
import org.apache.plc4x.java.api.messages.PlcReadRequest;
import org.apache.plc4x.java.api.messages.PlcReadResponse;
import org.apache.plc4x.java.api.types.PlcResponseCode;
import org.apache.plc4x.java.utils.cache.CachedPlcConnectionManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class Plc4xClientService {

    private static final Logger LOG = LoggerFactory.getLogger(Plc4xClientService.class);

    private final CachedPlcConnectionManager connectionManager;

    public Plc4xClientService(CachedPlcConnectionManager connectionManager) {
        this.connectionManager = connectionManager;
    }

    public Map<String, Object> getTagsValue(Map<String, Map<String, String>> iotAddr) {
        Map<String, Object> values = new HashMap<String, Object>();
        for (String key : iotAddr.keySet()) {
            values.putAll(getTagsValue(key, iotAddr.get(key)));
        }
        return values;
    }

    public Map<String, Object> getTagsValue(String url, Map<String, String> tags) {
        Map<String, Object> values = new HashMap<String, Object>();
        PlcConnection connection = null;
        try {
            connection = connectionManager.getConnection(url);
            if (!connection.isConnected()) {
                connection.connect();
            }
            PlcReadRequest.Builder builder = Objects.requireNonNull(connection).readRequestBuilder();
            for (Map.Entry<String, String> entry : tags.entrySet()) {
                builder.addTagAddress(entry.getKey(), entry.getValue());
            }
            PlcReadRequest readRequest = builder.build();
            PlcReadResponse asyncResponse = readRequest.execute().get(5, TimeUnit.SECONDS);
            for (String tagName : asyncResponse.getTagNames()) {
                if (asyncResponse.getResponseCode(tagName) == PlcResponseCode.OK) {
                    int numValues = asyncResponse.getNumberOfValues(tagName);
                    if (numValues == 1) {
                        values.put(tagName, asyncResponse.getObject(tagName));
                        //log.info("Tag Name: {} Value： {}", tagName, asyncResponse.getObject(tagName));
                    } else {
                        //log.info("Tag Nane: [" + tagName + "]:");
                        for (int i = 0; i < numValues; i++) {
                            values.put(tagName, asyncResponse.getObject(tagName));
                            //log.info("Tag Nanme: {}: [{}] : value:{}", tagName, i, asyncResponse.getObject(tagName, i));
                        }
                    }
                } else {
                    LOG.error("Error get tag：[" + tagName + "]: " + asyncResponse.getResponseCode(tagName).name());
                    values.put("Message", asyncResponse.getResponseCode(tagName).name());
                }
            }
        } catch (PlcConnectionException | InterruptedException | ExecutionException | TimeoutException e) {
            LOG.error("Error getting plc connection {}", e.getMessage());
            values.put("Message", e.getMessage());
        }
        //log.info("reading DATA DONE.");
        return values;
    }
}
