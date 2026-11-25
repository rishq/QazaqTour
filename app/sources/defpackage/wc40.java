package defpackage;

import android.graphics.Color;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wc40 extends cd40 {
    public static final int j;
    public static final int k;
    public final String b;
    public final ArrayList c;
    public final ArrayList d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    static {
        int iRgb = Color.rgb(12, 174, 206);
        j = Color.rgb(204, 204, 204);
        k = iRgb;
    }

    public wc40(String str, List list, Integer num, Integer num2, Integer num3, int i, int i2) {
        super("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.b = str;
        for (int i3 = 0; i3 < list.size(); i3++) {
            yc40 yc40Var = (yc40) list.get(i3);
            this.c.add(yc40Var);
            this.d.add(yc40Var);
        }
        this.e = num != null ? num.intValue() : j;
        this.f = num2 != null ? num2.intValue() : k;
        this.g = num3 != null ? num3.intValue() : 12;
        this.h = i;
        this.i = i2;
    }

    @Override // defpackage.dd40
    public final String f() {
        return this.b;
    }

    @Override // defpackage.dd40
    public final ArrayList h() {
        return this.d;
    }
}
