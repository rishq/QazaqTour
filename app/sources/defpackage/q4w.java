package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q4w implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ t4w c;

    public /* synthetic */ q4w(t4w t4wVar, byte b) {
        this.b = b;
        this.c = t4wVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        t4w t4wVar = this.c;
        switch (b) {
            case 0:
                return t4wVar.a.edit();
            case 1:
                return t4wVar.a.edit();
            case 2:
                long j = t4wVar.a.getLong("io.embrace.installtimestamp", -1L);
                if (j == -1) {
                    return null;
                }
                return Long.valueOf(j);
            default:
                return Boolean.valueOf(t4wVar.a.getBoolean("io.embrace.userispayer", false));
        }
    }
}
