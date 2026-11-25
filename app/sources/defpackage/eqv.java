package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.media.MediaCodec;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eqv extends zpv {
    public final eig j = new eig((byte) 9);
    public boolean k = true;
    public final StringBuilder l = new StringBuilder();
    public boolean m = false;
    public final ArrayList n = new ArrayList();

    public final void a(gqv gqvVar) {
        vz3 vz3Var = this.b;
        HashSet hashSet = (HashSet) vz3Var.d;
        y74 y74Var = gqvVar.g;
        int i = y74Var.c;
        if (i != -1) {
            this.m = true;
            int i2 = vz3Var.a;
            List list = gqv.j;
            if (list.indexOf(Integer.valueOf(i)) < list.indexOf(Integer.valueOf(i2))) {
                i = i2;
            }
            vz3Var.a = i;
        }
        Range rangeA = y74Var.a();
        Range range = ev2.h;
        boolean zEquals = rangeA.equals(range);
        StringBuilder sb = this.l;
        if (!zEquals) {
            zgl zglVar = (zgl) vz3Var.e;
            er2 er2Var = y74.k;
            boolean zEquals2 = ((Range) zglVar.b(er2Var, range)).equals(range);
            zgl zglVar2 = (zgl) vz3Var.e;
            if (zEquals2) {
                zglVar2.n(er2Var, rangeA);
            } else if (!((Range) zglVar2.b(er2Var, range)).equals(rangeA)) {
                this.k = false;
                String str = "Different ExpectedFrameRateRange values; current = " + ((Range) ((zgl) vz3Var.e).b(er2Var, range)) + ", new = " + rangeA;
                chj.F("ValidatingBuilder", str);
                sb.append(str);
            }
        }
        int iC = y74Var.c();
        if (iC != 0 && iC != 0) {
            ((zgl) vz3Var.e).n(mq10.h1, Integer.valueOf(iC));
        }
        int iD = y74Var.d();
        if (iD != 0 && iD != 0) {
            ((zgl) vz3Var.e).n(mq10.j1, Integer.valueOf(iD));
        }
        ((yhl) vz3Var.g).a.putAll((Map) y74Var.g.a);
        this.c.addAll(gqvVar.c);
        this.d.addAll(gqvVar.d);
        vz3Var.a(y74Var.e);
        this.e.addAll(gqvVar.e);
        cqv cqvVar = gqvVar.f;
        if (cqvVar != null) {
            this.n.add(cqvVar);
        }
        InputConfiguration inputConfiguration = gqvVar.i;
        if (inputConfiguration != null) {
            this.g = inputConfiguration;
        }
        ArrayList arrayList = gqvVar.a;
        LinkedHashSet<vu2> linkedHashSet = this.a;
        linkedHashSet.addAll(arrayList);
        hashSet.addAll(Collections.unmodifiableList(y74Var.a));
        ArrayList arrayList2 = new ArrayList();
        for (vu2 vu2Var : linkedHashSet) {
            arrayList2.add(vu2Var.a);
            Iterator it = vu2Var.b.iterator();
            while (it.hasNext()) {
                arrayList2.add((bt8) it.next());
            }
        }
        if (!arrayList2.containsAll(hashSet)) {
            chj.D("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
            this.k = false;
            sb.append("Invalid configuration due to capture request surfaces are not a subset of surfaces");
        }
        int i3 = gqvVar.h;
        int i4 = this.h;
        if (i3 != i4 && i3 != 0 && i4 != 0) {
            chj.D("ValidatingBuilder", "Invalid configuration due to that two non-default session types are set");
            this.k = false;
            sb.append("Invalid configuration due to that two non-default session types are set");
        } else if (i3 != 0) {
            this.h = i3;
        }
        vu2 vu2Var2 = gqvVar.b;
        if (vu2Var2 != null) {
            vu2 vu2Var3 = this.i;
            if (vu2Var3 == vu2Var2 || vu2Var3 == null) {
                this.i = vu2Var2;
            } else {
                chj.D("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                this.k = false;
                sb.append("Invalid configuration due to that two different postview output configs are set");
            }
        }
        vz3Var.c(y74Var.b);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a7 A[EDGE_INSN: B:38:0x00a7->B:39:0x00d8 BREAK  A[LOOP:0: B:16:0x0035->B:48:?]] */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x00a7, please report this as an issue */
    public final gqv b() {
        er2 er2Var;
        Range range;
        if (!this.k) {
            k530.l("Unsupported session configuration combination");
            return null;
        }
        ArrayList arrayList = new ArrayList(this.a);
        eig eigVar = this.j;
        if (eigVar.c) {
            Collections.sort(arrayList, new p(eigVar));
        }
        int i = this.h;
        vz3 vz3Var = this.b;
        if (i == 1 && arrayList.size() == 2 && !arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                bt8 bt8Var = ((vu2) it.next()).a;
                bt8Var.getClass();
                if (Intrinsics.f(bt8Var.j, MediaCodec.class)) {
                    HashSet hashSet = (HashSet) vz3Var.d;
                    if (!hashSet.isEmpty()) {
                        Iterator it2 = hashSet.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                zgl zglVar = (zgl) vz3Var.e;
                                er2Var = y74.k;
                                range = (Range) zglVar.b(er2Var, ev2.h);
                                if (range != null) {
                                    break;
                                }
                                if (((Number) range.getUpper()).intValue() >= 120) {
                                    range = null;
                                } else {
                                    range = null;
                                }
                                if (range != null) {
                                    break;
                                }
                                Range range2 = new Range(30, range.getUpper());
                                chj.D("HighSpeedFpsModifier", "Modified high-speed FPS range from " + range + " to " + range2);
                                ((zgl) vz3Var.e).n(er2Var, range2);
                                break;
                            }
                            bt8 bt8Var2 = (bt8) it2.next();
                            bt8Var2.getClass();
                            if (Intrinsics.f(bt8Var2.j, MediaCodec.class)) {
                                break;
                            }
                        }
                    } else {
                        zgl zglVar2 = (zgl) vz3Var.e;
                        er2Var = y74.k;
                        range = (Range) zglVar2.b(er2Var, ev2.h);
                        if (range != null) {
                            break;
                        }
                        if (((Number) range.getUpper()).intValue() >= 120 || !Intrinsics.f(range.getLower(), range.getUpper())) {
                            range = null;
                        }
                        if (range != null) {
                            break;
                        }
                        Range range3 = new Range(30, range.getUpper());
                        chj.D("HighSpeedFpsModifier", "Modified high-speed FPS range from " + range + " to " + range3);
                        ((zgl) vz3Var.e).n(er2Var, range3);
                        break;
                    }
                }
            }
        }
        return new gqv(arrayList, new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.e), vz3Var.e(), this.n.isEmpty() ? null : new zag(this, (byte) 3), this.g, this.h, this.i);
    }

    public final boolean c() {
        return this.m && this.k;
    }
}
