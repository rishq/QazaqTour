package defpackage;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.y;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cg5 implements equ {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ cg5(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.equ
    public final Bundle a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return ComponentActivity.i((ComponentActivity) obj);
            case 1:
                Map mapE = ((jju) obj).e();
                Bundle bundle = new Bundle();
                for (Map.Entry entry : mapE.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    bundle.putParcelableArrayList(str, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
                }
                return bundle;
            default:
                return ((y) obj).g0();
        }
    }
}
