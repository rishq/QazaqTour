package defpackage;

import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ax9 {
    public static final yw9 g = new yw9(Integer.valueOf(R.dimen.space_64));
    public final xw9 a;
    public final zw9 b;
    public final zw9 c;
    public final yw9 d;
    public final ww9 e;
    public final ww9 f;

    public ax9(int i, int i2, int i3, yw9 yw9Var, ww9 ww9Var, int i4) {
        yw9Var = (i4 & 8) != 0 ? g : yw9Var;
        int i5 = i4 & 16;
        rw9 rw9Var = rw9.b;
        ww9Var = i5 != 0 ? rw9Var : ww9Var;
        yw9Var.getClass();
        xw9 xw9Var = new xw9(i);
        zw9 zw9Var = new zw9(i2, new yw9(Integer.valueOf(R.dimen.space_24)));
        zw9 zw9Var2 = new zw9(i3, new yw9(Integer.valueOf(R.dimen.space_8)));
        this.a = xw9Var;
        this.b = zw9Var;
        this.c = zw9Var2;
        this.d = yw9Var;
        this.e = ww9Var;
        this.f = rw9Var;
    }
}
