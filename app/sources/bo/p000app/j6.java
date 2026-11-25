package bo.p000app;

import defpackage.sjk;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0011\b\u0014\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u0006\u001a\u00020\u00052\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000e"}, d2 = {"Lbo/app/j6;", "Lbo/app/h6;", "", "", "remoteAssetToLocalAssetPaths", "", "a", "y", "()Ljava/util/Map;", "remoteAssetToLocalAssetMap", "Lorg/json/JSONObject;", "json", "<init>", "(Lorg/json/JSONObject;)V", "android-sdk-base_release"}, k = 1, mv = {1, 6, 0})
public abstract class j6 extends h6 {
    private Map<String, String> h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(JSONObject jSONObject) {
        super(jSONObject);
        jSONObject.getClass();
        this.h = new LinkedHashMap();
    }

    @Override // bo.p000app.x2
    public void a(Map<String, String> remoteAssetToLocalAssetPaths) {
        remoteAssetToLocalAssetPaths.getClass();
        this.h = new HashMap(remoteAssetToLocalAssetPaths);
    }

    public Map<String, String> y() {
        return sjk.m(this.h);
    }
}
