package bo.p000app;

import com.braze.support.BrazeLogger;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j3 implements b2 {
    private static final String c = BrazeLogger.getBrazeLogTag((Class<?>) j3.class);
    protected final List<b2> b;

    public j3(List<b2> list) {
        this.b = list;
    }

    @Override // com.braze.models.IPutIntoJson
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public JSONArray getKey() {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<b2> it = this.b.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().getKey());
            }
            return jSONArray;
        } catch (Exception e) {
            BrazeLogger.e(c, "Caught exception creating Json.", e);
            return jSONArray;
        }
    }
}
