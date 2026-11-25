package defpackage;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m5w implements ifw {
    public final /* synthetic */ String b;
    public final /* synthetic */ p5w c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ o5w e;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m5w(String str, p5w p5wVar, int i, o5w o5wVar) {
        this.b = str;
        this.c = p5wVar;
        this.d = i;
        this.e = o5wVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    @Override // defpackage.ifw
    public final void c(qew qewVar) {
        int i;
        byte[] bArrBytes;
        p5w p5wVar = this.c;
        o5w o5wVar = this.e;
        m6t m6tVar = new m6t();
        String str = this.b;
        m6tVar.h(str);
        m6tVar.a("Content-Type", "image/*");
        n6t n6tVarB = m6tVar.b();
        hvp hvpVar = new hvp("SharingWorker", "retrieveImageAsByteArray - ".concat(str));
        int i2 = 0;
        do {
            try {
                hvpVar.e("Image retrieval attempt");
                kbt kbtVarExecute = FirebasePerfOkHttpClient.execute(p5wVar.o.newCall(n6tVarB));
                pbt pbtVar = kbtVarExecute.h;
                i = kbtVarExecute.e;
                bArrBytes = pbtVar != null ? pbtVar.bytes() : null;
                if (!kbtVarExecute.b() || bArrBytes == null) {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e) {
                        y.b("SharingWorker", "ignoring interruption", e);
                    }
                    i2++;
                } else {
                    if (!(bArrBytes.length == 0)) {
                        hvpVar.e("Successful image retrieval");
                        break;
                    } else {
                        Thread.sleep(1000L);
                        i2++;
                    }
                }
            } catch (Exception e2) {
                o5wVar.invoke(Boolean.FALSE, Integer.valueOf(i2), null);
                qewVar.c(e2);
                hvpVar.b("");
                return;
            }
        } while (i2 < this.d);
        if (bArrBytes != null) {
            if (!(bArrBytes.length == 0)) {
                hvpVar.e("Reading response body " + bArrBytes.length + " bytes");
                qewVar.b(bArrBytes);
                hvpVar.b("");
                o5wVar.invoke(Boolean.TRUE, Integer.valueOf(i2), Integer.valueOf(i));
                return;
            }
        }
        qewVar.a(new Exception("Unable to retrieve image"));
        o5wVar.invoke(Boolean.FALSE, Integer.valueOf(i2), Integer.valueOf(i));
        hvpVar.b("");
    }
}
