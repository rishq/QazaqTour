package defpackage;

import android.os.Bundle;
import io.ktor.http.ContentType;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k8n {
    public final CharSequence a;
    public final long b;
    public final j3q c;
    public final Bundle d = new Bundle();

    public k8n(String str, long j, j3q j3qVar) {
        this.a = str;
        this.b = j;
        this.c = j3qVar;
    }

    public static Bundle[] a(ArrayList arrayList) {
        Bundle[] bundleArr = new Bundle[arrayList.size()];
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            k8n k8nVar = (k8n) arrayList.get(i);
            j3q j3qVar = k8nVar.c;
            Bundle bundle = new Bundle();
            CharSequence charSequence = k8nVar.a;
            if (charSequence != null) {
                bundle.putCharSequence(ContentType.Text.TYPE, charSequence);
            }
            bundle.putLong(RtspHeaders.Values.TIME, k8nVar.b);
            if (j3qVar != null) {
                bundle.putCharSequence("sender", j3qVar.a);
                bundle.putParcelable("sender_person", j8n.a(shj.Z(j3qVar)));
            }
            bundle.putBundle("extras", k8nVar.d);
            bundleArr[i] = bundle;
        }
        return bundleArr;
    }
}
