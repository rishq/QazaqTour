package defpackage;

import android.util.Size;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zc5 implements Comparator {
    public final /* synthetic */ byte b = 1;
    public final boolean c;

    public zc5(phm phmVar, boolean z) {
        this.c = z;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                Size size = (Size) obj;
                Size size2 = (Size) obj2;
                int iSignum = Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
                return z ? iSignum * (-1) : iSignum;
            default:
                return Integer.valueOf(phm.P((al) obj, z)).compareTo(Integer.valueOf(phm.P((al) obj2, z)));
        }
    }

    public zc5(boolean z) {
        this.c = z;
    }
}
