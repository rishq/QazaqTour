package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bg implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ h0p c;

    public /* synthetic */ bg(h0p h0pVar, byte b) {
        this.b = b;
        this.c = h0pVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        h0p h0pVar = this.c;
        switch (b) {
            case 0:
                return Integer.valueOf(h0pVar.p());
            case 1:
                return Integer.valueOf(h0pVar.d.c());
            case 2:
                return Integer.valueOf(h0pVar.d.c());
            case 3:
                return Integer.valueOf(h0pVar.p());
            case 4:
                return Integer.valueOf(h0pVar.m());
            case 5:
                return Integer.valueOf(h0pVar.m());
            case 6:
                return Integer.valueOf(h0pVar.d.c());
            case 7:
                return Integer.valueOf(h0pVar.k.b() ? h0pVar.r.g() : h0pVar.d.c());
            case 8:
                return Integer.valueOf(h0pVar.m());
            case 9:
                return Integer.valueOf(h0pVar.d.c());
            case 10:
                return Boolean.valueOf(h0pVar.k.b());
            case 11:
                return Integer.valueOf(h0pVar.d.c());
            case 12:
                return Integer.valueOf(h0pVar.d.c());
            case 13:
                return Integer.valueOf(h0pVar.p());
            case 14:
                return Boolean.valueOf(h0pVar.k.b());
            case 15:
                return Integer.valueOf(h0pVar.p());
            default:
                return Integer.valueOf(h0pVar.d.c());
        }
    }
}
