package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ivt implements nsx, msx {
    public static final TreeMap j = new TreeMap();
    public final int b;
    public volatile String c;
    public final long[] d;
    public final double[] e;
    public final String[] f;
    public final byte[][] g;
    public final int[] h;
    public int i;

    public ivt(int i) {
        this.b = i;
        int i2 = i + 1;
        this.h = new int[i2];
        this.d = new long[i2];
        this.e = new double[i2];
        this.f = new String[i2];
        this.g = new byte[i2][];
    }

    public static final ivt a(int i, String str) {
        TreeMap treeMap = j;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (entryCeilingEntry != null) {
                treeMap.remove(entryCeilingEntry.getKey());
                ivt ivtVar = (ivt) entryCeilingEntry.getValue();
                ivtVar.c = str;
                ivtVar.i = i;
                return ivtVar;
            }
            Unit unit = Unit.a;
            ivt ivtVar2 = new ivt(i);
            ivtVar2.c = str;
            ivtVar2.i = i;
            return ivtVar2;
        }
    }

    @Override // defpackage.msx
    public final void G0(int i, byte[] bArr) {
        this.h[i] = 5;
        this.g[i] = bArr;
    }

    public final void b() {
        TreeMap treeMap = j;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.b), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                it.getClass();
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i;
                }
            }
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.nsx
    public final String m() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        k530.f("Required value was null.");
        return null;
    }

    @Override // defpackage.msx
    public final void p(int i, long j2) {
        this.h[i] = 2;
        this.d[i] = j2;
    }

    @Override // defpackage.nsx
    public final void q(msx msxVar) {
        int i = this.i;
        if (1 > i) {
            return;
        }
        int i2 = 1;
        while (true) {
            int i3 = this.h[i2];
            if (i3 == 1) {
                msxVar.t(i2);
            } else if (i3 == 2) {
                msxVar.p(i2, this.d[i2]);
            } else if (i3 == 3) {
                msxVar.s(this.e[i2], i2);
            } else if (i3 == 4) {
                String str = this.f[i2];
                if (str == null) {
                    k530.l("Required value was null.");
                    return;
                }
                msxVar.r0(i2, str);
            } else if (i3 == 5) {
                byte[] bArr = this.g[i2];
                if (bArr == null) {
                    k530.l("Required value was null.");
                    return;
                }
                msxVar.G0(i2, bArr);
            }
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // defpackage.msx
    public final void r0(int i, String str) {
        str.getClass();
        this.h[i] = 4;
        this.f[i] = str;
    }

    @Override // defpackage.msx
    public final void s(double d, int i) {
        this.h[i] = 3;
        this.e[i] = d;
    }

    @Override // defpackage.msx
    public final void t(int i) {
        this.h[i] = 1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
