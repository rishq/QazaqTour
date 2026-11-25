package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class qgw {
    public static final qzw a = uq50.b0(0.0f, 7, null);

    public static final w5x a(long j, j210 j210Var, String str, rk5 rk5Var, int i, int i2) {
        te1 te1Var = j210Var;
        if ((i2 & 2) != 0) {
            te1Var = a;
        }
        te1 te1Var2 = te1Var;
        if ((i2 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        wce wceVar = (wce) rk5Var;
        boolean zH = wceVar.h(vz4.f(j));
        Object objO0 = wceVar.o0();
        if (zH || objO0 == qk5.a) {
            o210 o210Var = new o210(ja1.s, new y31(vz4.f(j), (byte) 3));
            wceVar.R0(o210Var);
            objO0 = o210Var;
        }
        return ub1.d(new vz4(j), (o210) objO0, te1Var2, null, str2, null, wceVar, ((i << 3) & 896) | ((i << 6) & 57344), 8);
    }
}
