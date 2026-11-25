package defpackage;

import java.text.DecimalFormat;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wgr implements jhr {
    public static final wgr b = new wgr();
    public static final DecimalFormat c;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setMaximumFractionDigits(1);
        c = decimalFormat;
    }

    @Override // defpackage.jhr
    public final float c(ArrayList arrayList) {
        return arrayList.size();
    }

    @Override // defpackage.jhr
    public final cpy u(float f) {
        String str = c.format(Float.valueOf(f));
        str.getClass();
        return dpy.f(str);
    }
}
