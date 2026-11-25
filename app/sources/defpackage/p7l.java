package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p7l implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ hai c;

    public /* synthetic */ p7l(hai haiVar, byte b) {
        this.b = b;
        this.c = haiVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        hai haiVar = this.c;
        o7l o7lVar = (o7l) obj;
        rk5 rk5Var = (rk5) obj2;
        ((Integer) obj3).getClass();
        switch (b) {
            case 0:
                o7lVar.getClass();
                wce wceVar = (wce) rk5Var;
                wceVar.F0(-435191765);
                long j = haiVar.i.a(wceVar, 0).a;
                float fG0 = ln1.G0(haiVar.g, wceVar);
                boolean zG = wceVar.g(j) | wceVar.e(fG0);
                Object objO0 = wceVar.o0();
                if (zG || objO0 == pk5Var) {
                    objO0 = new q7l(j, fG0, (byte) 0);
                    wceVar.R0(objO0);
                }
                o7l o7lVarY = yg8.y(o7lVar, (Function1) objO0);
                wceVar.w(false);
                return o7lVarY;
            default:
                o7lVar.getClass();
                wce wceVar2 = (wce) rk5Var;
                wceVar2.F0(1371145364);
                long j2 = haiVar.i.a(wceVar2, 0).a;
                float fG1 = ln1.G0(haiVar.g, wceVar2);
                boolean zG2 = wceVar2.g(j2) | wceVar2.e(fG1);
                Object objO1 = wceVar2.o0();
                if (zG2 || objO1 == pk5Var) {
                    objO1 = new q7l(j2, fG1, (byte) 1);
                    wceVar2.R0(objO1);
                }
                o7l o7lVarY2 = yg8.y(o7lVar, (Function1) objO1);
                wceVar2.w(false);
                return o7lVarY2;
        }
    }
}
