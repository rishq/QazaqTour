package defpackage;

import com.google.android.gms.common.Feature;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class kp60 {
    public static final Feature a;
    public static final Feature[] b;

    static {
        Feature feature = new Feature("app_client", 4L);
        Feature feature2 = new Feature("carrier_auth", 1L);
        Feature feature3 = new Feature("wear3_oem_companion", 1L);
        a = feature3;
        b = new Feature[]{feature, feature2, feature3, new Feature("wear_await_data_sync_complete", 1L), new Feature("wear_backup_restore", 6L), new Feature("wear_consent", 2L), new Feature("wear_consent_recordoptin", 1L), new Feature("wear_consent_recordoptin_swaadl", 1L), new Feature("wear_consent_supervised", 1L), new Feature("wear_get_phone_switching_feature_status", 1L), new Feature("wear_fast_pair_account_key_sync", 1L), new Feature("wear_fast_pair_get_account_keys", 1L), new Feature("wear_get_related_configs", 1L), new Feature("wear_get_node_id", 1L), new Feature("wear_retry_connection", 1L), new Feature("wear_set_cloud_sync_setting_by_node", 1L), new Feature("wear_update_config", 1L), new Feature("wear_update_connection_retry_strategy", 1L), new Feature("wearable_services", 1L), new Feature("wear_cancel_migration", 1L), new Feature("wear_customizable_screens", 2L), new Feature("wear_wifi_immediate_connect", 1L), new Feature("wear_get_node_active_network_metered", 1L)};
    }
}
