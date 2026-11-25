package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cg8 {
    public static final /* synthetic */ dgh[] f = {new khl(cg8.class, "responsesPreference", "getResponsesPreference()Ljava/lang/String;", 0), new khl(cg8.class, "loadingDelayMsPreference", "getLoadingDelayMsPreference()J", 0), new khl(cg8.class, "shouldPersistPreference", "getShouldPersistPreference()Z", 0)};
    public final u8h a;
    public final v0s b;
    public final v0s c;
    public final v0s d;
    public final ycd e;

    public cg8(ozq ozqVar, u8h u8hVar) {
        ozqVar.getClass();
        u8hVar.getClass();
        this.a = u8hVar;
        kzq kzqVar = kzq.Apply;
        this.b = ozqVar.c(yf8.d, "", kzqVar);
        this.c = ozqVar.c(zf8.d, -1L, kzqVar);
        Boolean bool = Boolean.FALSE;
        ag8 ag8Var = ag8.d;
        this.d = ozqVar.c(ag8Var, bool, kzqVar);
        this.e = ozqVar.b(ag8Var, bool);
    }

    public final boolean a() {
        return ((Boolean) this.d.getValue(this, f[2])).booleanValue();
    }

    public final void b(List list) {
        list.getClass();
        u8h u8hVar = this.a;
        u8hVar.getClass();
        String strC = u8hVar.c(new a52(wf8.Companion.serializer(), (byte) 0), list);
        this.b.setValue(this, f[0], strC);
    }
}
