package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class leg {
    public static final List b = iz4.j(aeg.c, heg.c, feg.c, beg.c, eeg.c, zdg.c, ieg.c, geg.c, ceg.c, jeg.c, deg.c, keg.c);
    public final String a;

    public leg(String str) {
        this.a = str;
    }

    public final float a() {
        int iC = c();
        double d = iC & Integer.MAX_VALUE;
        int iB = b();
        return ((float) ((((double) ((iC >>> 31) << 30)) * 2.0d) + d)) / ((float) ((((double) ((iB >>> 31) << 30)) * 2.0d) + ((double) (Integer.MAX_VALUE & iB))));
    }

    public int b() {
        return 1;
    }

    public int c() {
        return 1;
    }
}
