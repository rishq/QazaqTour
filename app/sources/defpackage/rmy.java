package defpackage;

import android.graphics.PointF;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rmy extends s39 {
    public final /* synthetic */ dmj g;
    public final /* synthetic */ s39 h;
    public final /* synthetic */ uk9 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rmy(dmj dmjVar, s39 s39Var, uk9 uk9Var) {
        super((byte) 14);
        this.g = dmjVar;
        this.h = s39Var;
        this.i = uk9Var;
    }

    @Override // defpackage.s39
    public final Object D(dmj dmjVar) {
        float f = dmjVar.a;
        float f2 = dmjVar.b;
        String str = ((uk9) dmjVar.c).a;
        String str2 = ((uk9) dmjVar.d).a;
        float f3 = dmjVar.e;
        float f4 = dmjVar.f;
        float f5 = dmjVar.g;
        dmj dmjVar2 = this.g;
        dmjVar2.a = f;
        dmjVar2.b = f2;
        dmjVar2.c = str;
        dmjVar2.d = str2;
        dmjVar2.e = f3;
        dmjVar2.f = f4;
        dmjVar2.g = f5;
        String str3 = (String) this.h.D(dmjVar2);
        uk9 uk9Var = (uk9) (dmjVar.f == 1.0f ? dmjVar.d : dmjVar.c);
        String str4 = uk9Var.b;
        float f6 = uk9Var.c;
        tk9 tk9Var = uk9Var.d;
        int i = uk9Var.e;
        float f7 = uk9Var.f;
        float f8 = uk9Var.g;
        int i2 = uk9Var.h;
        int i3 = uk9Var.i;
        float f9 = uk9Var.j;
        boolean z = uk9Var.k;
        PointF pointF = uk9Var.l;
        PointF pointF2 = uk9Var.m;
        uk9 uk9Var2 = this.i;
        uk9Var2.a = str3;
        uk9Var2.b = str4;
        uk9Var2.c = f6;
        uk9Var2.d = tk9Var;
        uk9Var2.e = i;
        uk9Var2.f = f7;
        uk9Var2.g = f8;
        uk9Var2.h = i2;
        uk9Var2.i = i3;
        uk9Var2.j = f9;
        uk9Var2.k = z;
        uk9Var2.l = pointF;
        uk9Var2.m = pointF2;
        return uk9Var2;
    }
}
