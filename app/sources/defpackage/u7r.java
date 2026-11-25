package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum u7r {
    PUBLIC("urn:qazaqtour:visibility:public"),
    FOLLOWERS_ONLY("urn:qazaqtour:visibility:followers-only"),
    ONLY_ME("urn:qazaqtour:visibility:private");

    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
    private final String apiValue;

    u7r(String str) {
        this.apiValue = str;
    }

    public static wra getEntries() {
        return $ENTRIES;
    }

    public final String getApiValue() {
        return this.apiValue;
    }
}
