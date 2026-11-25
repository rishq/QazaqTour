package defpackage;

import android.os.SystemClock;
import ch.qos.logback.classic.Level;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jiu {
    public final cu a;
    public final w120 b;
    public final o220 c;
    public final hm2 d;
    public final ky10 e;
    public final to6 f;
    public final ofy g;
    public final ts h;
    public final g1t i;

    public jiu(cu cuVar, w120 w120Var, o220 o220Var, hm2 hm2Var, ky10 ky10Var, to6 to6Var, ofy ofyVar, ts tsVar, g1t g1tVar) {
        o220Var.getClass();
        hm2Var.getClass();
        ky10Var.getClass();
        to6Var.getClass();
        ofyVar.getClass();
        this.a = cuVar;
        this.b = w120Var;
        this.c = o220Var;
        this.d = hm2Var;
        this.e = ky10Var;
        this.f = to6Var;
        this.g = ofyVar;
        this.h = tsVar;
        this.i = g1tVar;
    }

    public final void a(SaveToListItem saveToListItem, to6 to6Var) {
        to6Var.getClass();
        ln1.f0(to6Var, null, null, new gmq((Object) this, (Object) saveToListItem, (Object) to6Var, (Continuation) null, (byte) 24), 3);
    }

    public final void b(long j, x120 x120Var, to6 to6Var) {
        x120Var.getClass();
        to6Var.getClass();
        a(new SaveToListItem(j, x120Var, 0L, 12), to6Var);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:29:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:32:0x0103  */
    /* JADX WARN: Code duplicated, block: B:36:0x011e  */
    /* JADX WARN: Code duplicated, block: B:39:0x012b  */
    /* JADX WARN: Code duplicated, block: B:40:0x012f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0132  */
    /* JADX WARN: Code duplicated, block: B:45:0x0158  */
    /* JADX WARN: Code duplicated, block: B:48:0x0163 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:50:0x0167 A[PHI: r3 r4 r6 r9 r10 r12 r15
  0x0167: PHI (r3v16 int) = (r3v14 int), (r3v22 int), (r3v22 int) binds: [B:51:0x0169, B:47:0x0161, B:48:0x0163] A[DONT_GENERATE, DONT_INLINE]
  0x0167: PHI (r4v6 diu) = (r4v3 diu), (r4v9 diu), (r4v9 diu) binds: [B:51:0x0169, B:47:0x0161, B:48:0x0163] A[DONT_GENERATE, DONT_INLINE]
  0x0167: PHI (r6v10 long) = (r6v8 long), (r6v12 long), (r6v12 long) binds: [B:51:0x0169, B:47:0x0161, B:48:0x0163] A[DONT_GENERATE, DONT_INLINE]
  0x0167: PHI (r9v12 com.qazaqtour.cmty.saving.ui.SaveToListItem) = 
  (r9v9 com.qazaqtour.cmty.saving.ui.SaveToListItem)
  (r9v20 com.qazaqtour.cmty.saving.ui.SaveToListItem)
  (r9v20 com.qazaqtour.cmty.saving.ui.SaveToListItem)
 binds: [B:51:0x0169, B:47:0x0161, B:48:0x0163] A[DONT_GENERATE, DONT_INLINE]
  0x0167: PHI (r10v10 to6) = (r10v8 to6), (r10v12 to6), (r10v12 to6) binds: [B:51:0x0169, B:47:0x0161, B:48:0x0163] A[DONT_GENERATE, DONT_INLINE]
  0x0167: PHI (r12v5 java.util.Set) = (r12v2 java.util.Set), (r12v14 java.util.Set), (r12v14 java.util.Set) binds: [B:51:0x0169, B:47:0x0161, B:48:0x0163] A[DONT_GENERATE, DONT_INLINE]
  0x0167: PHI (r15v4 j220) = (r15v1 j220), (r15v6 j220), (r15v6 j220) binds: [B:51:0x0169, B:47:0x0161, B:48:0x0163] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:51:0x0169  */
    /* JADX WARN: Code duplicated, block: B:53:0x016d  */
    /* JADX WARN: Code duplicated, block: B:54:0x016f  */
    /* JADX WARN: Code duplicated, block: B:57:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:58:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:61:0x0209  */
    /* JADX WARN: Code duplicated, block: B:64:0x0248  */
    /* JADX WARN: Code duplicated, block: B:67:0x024e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0252  */
    /* JADX WARN: Code duplicated, block: B:72:0x0281  */
    /* JADX WARN: Code duplicated, block: B:74:0x0287  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object c(SaveToListItem saveToListItem, to6 to6Var, yk6 yk6Var) {
        iiu iiuVar;
        long jElapsedRealtime;
        SaveToListItem saveToListItem2;
        to6 to6Var2;
        Object obj;
        j220 j220Var;
        long j;
        Object objE;
        to6 to6Var3;
        j220 j220Var2;
        SaveToListItem saveToListItem3;
        long j2;
        Set set;
        int i;
        Object objA;
        Set set2;
        j220 j220Var3;
        to6 to6Var4;
        long j3;
        int i2;
        diu diuVar;
        ciu ciuVar;
        j220 j220Var4;
        Object objH;
        boolean z;
        boolean z2;
        ofy ofyVar;
        boolean z3;
        Set set3;
        SaveToListItem saveToListItem4;
        String str;
        to6 to6Var5;
        cu cuVar;
        int i3;
        long j4;
        long j5;
        boolean z4;
        if (yk6Var instanceof iiu) {
            iiuVar = (iiu) yk6Var;
            int i4 = iiuVar.q;
            if ((i4 & Level.ALL_INT) != 0) {
                iiuVar.q = i4 - Level.ALL_INT;
            } else {
                iiuVar = new iiu(this, yk6Var);
            }
        } else {
            iiuVar = new iiu(this, yk6Var);
        }
        iiu iiuVar2 = iiuVar;
        Object obj2 = iiuVar2.o;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i5 = iiuVar2.q;
        byte b = 2;
        ky10 ky10Var = this.e;
        ofy ofyVar2 = this.g;
        Continuation continuation = null;
        switch (i5) {
            case 0:
                hzg.W(obj2);
                jElapsedRealtime = SystemClock.elapsedRealtime();
                saveToListItem2 = saveToListItem;
                iiuVar2.h = saveToListItem2;
                iiuVar2.i = to6Var;
                iiuVar2.m = jElapsedRealtime;
                iiuVar2.q = 1;
                Object objK0 = ln1.K0(ky10Var.a, new gp10(ky10Var, continuation, b), iiuVar2);
                if (objK0 != vo6Var) {
                    to6Var2 = to6Var;
                    obj = objK0;
                    j220Var = (j220) obj;
                    long jP = this.d.k.p();
                    long j6 = saveToListItem2.b;
                    iiuVar2.h = saveToListItem2;
                    iiuVar2.i = to6Var2;
                    iiuVar2.j = j220Var;
                    iiuVar2.m = jElapsedRealtime;
                    iiuVar2.q = 2;
                    j = jElapsedRealtime;
                    objE = this.b.e(jP, j6, iiuVar2);
                    if (objE != vo6Var) {
                        to6Var3 = to6Var2;
                        j220Var2 = j220Var;
                        saveToListItem3 = saveToListItem2;
                        obj2 = objE;
                        j2 = j;
                        set = (Set) obj2;
                        if (j220Var2 == null && set.contains(j220Var2)) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        iiuVar2.h = saveToListItem3;
                        iiuVar2.i = to6Var3;
                        iiuVar2.j = j220Var2;
                        iiuVar2.k = set;
                        iiuVar2.m = j2;
                        iiuVar2.n = i;
                        iiuVar2.q = 3;
                        objA = ky10Var.a(iiuVar2);
                        if (objA != vo6Var) {
                            set2 = set;
                            j220Var3 = j220Var2;
                            obj2 = objA;
                            to6Var4 = to6Var3;
                            j3 = j2;
                            i2 = i;
                            diuVar = (diu) obj2;
                            if (diuVar instanceof ciu) {
                                ciuVar = (ciu) diuVar;
                            } else {
                                ciuVar = continuation;
                            }
                            if (ciuVar != 0) {
                                j220Var4 = j220Var3;
                                long j7 = ciuVar.b;
                                iiuVar2.h = saveToListItem3;
                                iiuVar2.i = to6Var4;
                                iiuVar2.j = j220Var4;
                                iiuVar2.k = set2;
                                iiuVar2.l = diuVar;
                                iiuVar2.m = j3;
                                iiuVar2.n = i2;
                                iiuVar2.q = 4;
                                objH = ((p320) this.c).h(j7, iiuVar2);
                                if (objH != vo6Var) {
                                    j220Var3 = j220Var4;
                                    ect ectVar = gct.c;
                                    boolean z5 = objH instanceof fct;
                                    if (set2.isEmpty() || z5) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (i2 != 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    saveToListItem3.getClass();
                                    set2.getClass();
                                    diuVar.getClass();
                                    ofyVar = ofyVar2;
                                    z3 = z;
                                    set3 = null;
                                    tfj.c(ofyVar2.a(), "SaveToListItemClickHandler", d6e.B("List item ", b120.b(saveToListItem3.b), " clicked"), null, 12);
                                    tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Currently viewing list: " + j220Var3, null, 12);
                                    saveToListItem4 = saveToListItem3;
                                    tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Lists containing this list item: ".concat(CollectionsKt.b0(set2, null, null, null, null, 63)), null, 12);
                                    tfj.c(ofyVar.a(), "SaveToListItemClickHandler", d6e.p("Is this list item already in the current list being viewed? ", z2), null, 12);
                                    tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Previous save action: " + diuVar, null, 12);
                                    tfj tfjVarA = ofyVar.a();
                                    if (z3) {
                                        str = "no";
                                    } else {
                                        str = "yes";
                                    }
                                    tfj.c(tfjVarA, "SaveToListItemClickHandler", "Is this list item already in the most recently saved-to list? ".concat(str), null, 12);
                                    to6Var5 = this.f;
                                    if (i2 != 0) {
                                        long j8 = j220Var3.a;
                                        iiuVar2.h = null;
                                        iiuVar2.i = null;
                                        iiuVar2.j = null;
                                        iiuVar2.k = null;
                                        iiuVar2.l = null;
                                        iiuVar2.m = j3;
                                        iiuVar2.n = i2;
                                        iiuVar2.q = 5;
                                        Continuation continuation2 = null;
                                        byte b2 = HttpConstants.CR;
                                        g1t g1tVar = this.i;
                                        ln1.f0(to6Var5, null, null, new wc1(g1tVar, saveToListItem4, j8, continuation2, b2), 3);
                                        ln1.f0(to6Var4, null, null, new ji1((Object) g1tVar, j8, (Object) saveToListItem4, continuation2, (byte) 21), 3);
                                        if (Unit.a != vo6Var) {
                                            j5 = j3;
                                            j3 = j5;
                                            i3 = 12;
                                            z4 = false;
                                            Boolean boolValueOf = Boolean.valueOf(z4);
                                            tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                            return boolValueOf;
                                        }
                                    } else {
                                        cuVar = this.a;
                                        if (!z3) {
                                            i3 = 12;
                                            tfj.i(ofyVar.a(), "SaveToListItemClickHandler", "Showing save drawer", null, 12);
                                            cuVar.b(saveToListItem4);
                                            z4 = false;
                                            Boolean boolValueOf2 = Boolean.valueOf(z4);
                                            tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                            return boolValueOf2;
                                        }
                                        iiuVar2.h = null;
                                        iiuVar2.i = null;
                                        iiuVar2.j = null;
                                        iiuVar2.k = null;
                                        iiuVar2.l = null;
                                        iiuVar2.m = j3;
                                        iiuVar2.n = i2;
                                        iiuVar2.q = 6;
                                        ln1.f0(to6Var5, null, null, new rs(diuVar, this.h, saveToListItem4, to6Var4, cuVar, null), 3);
                                        if (Unit.a != vo6Var) {
                                            j4 = j3;
                                            j3 = j4;
                                            i3 = 12;
                                            z4 = true;
                                            Boolean boolValueOf3 = Boolean.valueOf(z4);
                                            tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                            return boolValueOf3;
                                        }
                                    }
                                }
                            } else {
                                z = false;
                                if (i2 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                saveToListItem3.getClass();
                                set2.getClass();
                                diuVar.getClass();
                                ofyVar = ofyVar2;
                                z3 = z;
                                set3 = null;
                                tfj.c(ofyVar2.a(), "SaveToListItemClickHandler", d6e.B("List item ", b120.b(saveToListItem3.b), " clicked"), null, 12);
                                tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Currently viewing list: " + j220Var3, null, 12);
                                saveToListItem4 = saveToListItem3;
                                tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Lists containing this list item: ".concat(CollectionsKt.b0(set2, null, null, null, null, 63)), null, 12);
                                tfj.c(ofyVar.a(), "SaveToListItemClickHandler", d6e.p("Is this list item already in the current list being viewed? ", z2), null, 12);
                                tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Previous save action: " + diuVar, null, 12);
                                tfj tfjVarA2 = ofyVar.a();
                                if (z3) {
                                    str = "no";
                                } else {
                                    str = "yes";
                                }
                                tfj.c(tfjVarA2, "SaveToListItemClickHandler", "Is this list item already in the most recently saved-to list? ".concat(str), null, 12);
                                to6Var5 = this.f;
                                if (i2 != 0) {
                                    long j9 = j220Var3.a;
                                    iiuVar2.h = null;
                                    iiuVar2.i = null;
                                    iiuVar2.j = null;
                                    iiuVar2.k = null;
                                    iiuVar2.l = null;
                                    iiuVar2.m = j3;
                                    iiuVar2.n = i2;
                                    iiuVar2.q = 5;
                                    Continuation continuation3 = null;
                                    byte b3 = HttpConstants.CR;
                                    g1t g1tVar2 = this.i;
                                    ln1.f0(to6Var5, null, null, new wc1(g1tVar2, saveToListItem4, j9, continuation3, b3), 3);
                                    ln1.f0(to6Var4, null, null, new ji1((Object) g1tVar2, j9, (Object) saveToListItem4, continuation3, (byte) 21), 3);
                                    if (Unit.a != vo6Var) {
                                        j5 = j3;
                                        j3 = j5;
                                        i3 = 12;
                                        z4 = false;
                                        Boolean boolValueOf4 = Boolean.valueOf(z4);
                                        tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                        return boolValueOf4;
                                    }
                                } else {
                                    cuVar = this.a;
                                    if (!z3) {
                                        i3 = 12;
                                        tfj.i(ofyVar.a(), "SaveToListItemClickHandler", "Showing save drawer", null, 12);
                                        cuVar.b(saveToListItem4);
                                        z4 = false;
                                        Boolean boolValueOf5 = Boolean.valueOf(z4);
                                        tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                        return boolValueOf5;
                                    }
                                    iiuVar2.h = null;
                                    iiuVar2.i = null;
                                    iiuVar2.j = null;
                                    iiuVar2.k = null;
                                    iiuVar2.l = null;
                                    iiuVar2.m = j3;
                                    iiuVar2.n = i2;
                                    iiuVar2.q = 6;
                                    ln1.f0(to6Var5, null, null, new rs(diuVar, this.h, saveToListItem4, to6Var4, cuVar, null), 3);
                                    if (Unit.a != vo6Var) {
                                        j4 = j3;
                                        j3 = j4;
                                        i3 = 12;
                                        z4 = true;
                                        Boolean boolValueOf6 = Boolean.valueOf(z4);
                                        tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                        return boolValueOf6;
                                    }
                                }
                            }
                        }
                    }
                }
                return vo6Var;
            case 1:
                jElapsedRealtime = iiuVar2.m;
                to6 to6Var6 = iiuVar2.i;
                SaveToListItem saveToListItem5 = iiuVar2.h;
                hzg.W(obj2);
                obj = obj2;
                saveToListItem2 = saveToListItem5;
                to6Var2 = to6Var6;
                j220Var = (j220) obj;
                long jP2 = this.d.k.p();
                long j10 = saveToListItem2.b;
                iiuVar2.h = saveToListItem2;
                iiuVar2.i = to6Var2;
                iiuVar2.j = j220Var;
                iiuVar2.m = jElapsedRealtime;
                iiuVar2.q = 2;
                j = jElapsedRealtime;
                objE = this.b.e(jP2, j10, iiuVar2);
                if (objE != vo6Var) {
                    to6Var3 = to6Var2;
                    j220Var2 = j220Var;
                    saveToListItem3 = saveToListItem2;
                    obj2 = objE;
                    j2 = j;
                    set = (Set) obj2;
                    if (j220Var2 == null) {
                        i = 0;
                    } else {
                        i = 0;
                    }
                    iiuVar2.h = saveToListItem3;
                    iiuVar2.i = to6Var3;
                    iiuVar2.j = j220Var2;
                    iiuVar2.k = set;
                    iiuVar2.m = j2;
                    iiuVar2.n = i;
                    iiuVar2.q = 3;
                    objA = ky10Var.a(iiuVar2);
                    if (objA != vo6Var) {
                        set2 = set;
                        j220Var3 = j220Var2;
                        obj2 = objA;
                        to6Var4 = to6Var3;
                        j3 = j2;
                        i2 = i;
                        diuVar = (diu) obj2;
                        if (diuVar instanceof ciu) {
                            ciuVar = (ciu) diuVar;
                        } else {
                            ciuVar = continuation;
                        }
                        if (ciuVar != 0) {
                            j220Var4 = j220Var3;
                            long j11 = ciuVar.b;
                            iiuVar2.h = saveToListItem3;
                            iiuVar2.i = to6Var4;
                            iiuVar2.j = j220Var4;
                            iiuVar2.k = set2;
                            iiuVar2.l = diuVar;
                            iiuVar2.m = j3;
                            iiuVar2.n = i2;
                            iiuVar2.q = 4;
                            objH = ((p320) this.c).h(j11, iiuVar2);
                            if (objH != vo6Var) {
                                j220Var3 = j220Var4;
                                ect ectVar2 = gct.c;
                                boolean z6 = objH instanceof fct;
                                if (set2.isEmpty()) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                                if (i2 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                saveToListItem3.getClass();
                                set2.getClass();
                                diuVar.getClass();
                                ofyVar = ofyVar2;
                                z3 = z;
                                set3 = null;
                                tfj.c(ofyVar2.a(), "SaveToListItemClickHandler", d6e.B("List item ", b120.b(saveToListItem3.b), " clicked"), null, 12);
                                tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Currently viewing list: " + j220Var3, null, 12);
                                saveToListItem4 = saveToListItem3;
                                tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Lists containing this list item: ".concat(CollectionsKt.b0(set2, null, null, null, null, 63)), null, 12);
                                tfj.c(ofyVar.a(), "SaveToListItemClickHandler", d6e.p("Is this list item already in the current list being viewed? ", z2), null, 12);
                                tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Previous save action: " + diuVar, null, 12);
                                tfj tfjVarA3 = ofyVar.a();
                                if (z3) {
                                    str = "no";
                                } else {
                                    str = "yes";
                                }
                                tfj.c(tfjVarA3, "SaveToListItemClickHandler", "Is this list item already in the most recently saved-to list? ".concat(str), null, 12);
                                to6Var5 = this.f;
                                if (i2 != 0) {
                                    long j12 = j220Var3.a;
                                    iiuVar2.h = null;
                                    iiuVar2.i = null;
                                    iiuVar2.j = null;
                                    iiuVar2.k = null;
                                    iiuVar2.l = null;
                                    iiuVar2.m = j3;
                                    iiuVar2.n = i2;
                                    iiuVar2.q = 5;
                                    Continuation continuation4 = null;
                                    byte b4 = HttpConstants.CR;
                                    g1t g1tVar3 = this.i;
                                    ln1.f0(to6Var5, null, null, new wc1(g1tVar3, saveToListItem4, j12, continuation4, b4), 3);
                                    ln1.f0(to6Var4, null, null, new ji1((Object) g1tVar3, j12, (Object) saveToListItem4, continuation4, (byte) 21), 3);
                                    if (Unit.a != vo6Var) {
                                        j5 = j3;
                                        j3 = j5;
                                        i3 = 12;
                                        z4 = false;
                                        Boolean boolValueOf7 = Boolean.valueOf(z4);
                                        tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                        return boolValueOf7;
                                    }
                                } else {
                                    cuVar = this.a;
                                    if (!z3) {
                                        i3 = 12;
                                        tfj.i(ofyVar.a(), "SaveToListItemClickHandler", "Showing save drawer", null, 12);
                                        cuVar.b(saveToListItem4);
                                        z4 = false;
                                        Boolean boolValueOf8 = Boolean.valueOf(z4);
                                        tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                        return boolValueOf8;
                                    }
                                    iiuVar2.h = null;
                                    iiuVar2.i = null;
                                    iiuVar2.j = null;
                                    iiuVar2.k = null;
                                    iiuVar2.l = null;
                                    iiuVar2.m = j3;
                                    iiuVar2.n = i2;
                                    iiuVar2.q = 6;
                                    ln1.f0(to6Var5, null, null, new rs(diuVar, this.h, saveToListItem4, to6Var4, cuVar, null), 3);
                                    if (Unit.a != vo6Var) {
                                        j4 = j3;
                                        j3 = j4;
                                        i3 = 12;
                                        z4 = true;
                                        Boolean boolValueOf9 = Boolean.valueOf(z4);
                                        tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                        return boolValueOf9;
                                    }
                                }
                            }
                        } else {
                            z = false;
                            if (i2 != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            saveToListItem3.getClass();
                            set2.getClass();
                            diuVar.getClass();
                            ofyVar = ofyVar2;
                            z3 = z;
                            set3 = null;
                            tfj.c(ofyVar2.a(), "SaveToListItemClickHandler", d6e.B("List item ", b120.b(saveToListItem3.b), " clicked"), null, 12);
                            tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Currently viewing list: " + j220Var3, null, 12);
                            saveToListItem4 = saveToListItem3;
                            tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Lists containing this list item: ".concat(CollectionsKt.b0(set2, null, null, null, null, 63)), null, 12);
                            tfj.c(ofyVar.a(), "SaveToListItemClickHandler", d6e.p("Is this list item already in the current list being viewed? ", z2), null, 12);
                            tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Previous save action: " + diuVar, null, 12);
                            tfj tfjVarA4 = ofyVar.a();
                            if (z3) {
                                str = "no";
                            } else {
                                str = "yes";
                            }
                            tfj.c(tfjVarA4, "SaveToListItemClickHandler", "Is this list item already in the most recently saved-to list? ".concat(str), null, 12);
                            to6Var5 = this.f;
                            if (i2 != 0) {
                                long j13 = j220Var3.a;
                                iiuVar2.h = null;
                                iiuVar2.i = null;
                                iiuVar2.j = null;
                                iiuVar2.k = null;
                                iiuVar2.l = null;
                                iiuVar2.m = j3;
                                iiuVar2.n = i2;
                                iiuVar2.q = 5;
                                Continuation continuation5 = null;
                                byte b5 = HttpConstants.CR;
                                g1t g1tVar4 = this.i;
                                ln1.f0(to6Var5, null, null, new wc1(g1tVar4, saveToListItem4, j13, continuation5, b5), 3);
                                ln1.f0(to6Var4, null, null, new ji1((Object) g1tVar4, j13, (Object) saveToListItem4, continuation5, (byte) 21), 3);
                                if (Unit.a != vo6Var) {
                                    j5 = j3;
                                    j3 = j5;
                                    i3 = 12;
                                    z4 = false;
                                    Boolean boolValueOf10 = Boolean.valueOf(z4);
                                    tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                    return boolValueOf10;
                                }
                            } else {
                                cuVar = this.a;
                                if (!z3) {
                                    i3 = 12;
                                    tfj.i(ofyVar.a(), "SaveToListItemClickHandler", "Showing save drawer", null, 12);
                                    cuVar.b(saveToListItem4);
                                    z4 = false;
                                    Boolean boolValueOf11 = Boolean.valueOf(z4);
                                    tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                    return boolValueOf11;
                                }
                                iiuVar2.h = null;
                                iiuVar2.i = null;
                                iiuVar2.j = null;
                                iiuVar2.k = null;
                                iiuVar2.l = null;
                                iiuVar2.m = j3;
                                iiuVar2.n = i2;
                                iiuVar2.q = 6;
                                ln1.f0(to6Var5, null, null, new rs(diuVar, this.h, saveToListItem4, to6Var4, cuVar, null), 3);
                                if (Unit.a != vo6Var) {
                                    j4 = j3;
                                    j3 = j4;
                                    i3 = 12;
                                    z4 = true;
                                    Boolean boolValueOf12 = Boolean.valueOf(z4);
                                    tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                    return boolValueOf12;
                                }
                            }
                        }
                    }
                }
                return vo6Var;
            case 2:
                j2 = iiuVar2.m;
                j220Var2 = iiuVar2.j;
                to6Var3 = iiuVar2.i;
                saveToListItem3 = iiuVar2.h;
                hzg.W(obj2);
                set = (Set) obj2;
                if (j220Var2 == null) {
                    i = 0;
                } else {
                    i = 0;
                }
                iiuVar2.h = saveToListItem3;
                iiuVar2.i = to6Var3;
                iiuVar2.j = j220Var2;
                iiuVar2.k = set;
                iiuVar2.m = j2;
                iiuVar2.n = i;
                iiuVar2.q = 3;
                objA = ky10Var.a(iiuVar2);
                if (objA != vo6Var) {
                    set2 = set;
                    j220Var3 = j220Var2;
                    obj2 = objA;
                    to6Var4 = to6Var3;
                    j3 = j2;
                    i2 = i;
                    diuVar = (diu) obj2;
                    if (diuVar instanceof ciu) {
                        ciuVar = (ciu) diuVar;
                    } else {
                        ciuVar = continuation;
                    }
                    if (ciuVar != 0) {
                        j220Var4 = j220Var3;
                        long j14 = ciuVar.b;
                        iiuVar2.h = saveToListItem3;
                        iiuVar2.i = to6Var4;
                        iiuVar2.j = j220Var4;
                        iiuVar2.k = set2;
                        iiuVar2.l = diuVar;
                        iiuVar2.m = j3;
                        iiuVar2.n = i2;
                        iiuVar2.q = 4;
                        objH = ((p320) this.c).h(j14, iiuVar2);
                        if (objH != vo6Var) {
                            j220Var3 = j220Var4;
                            ect ectVar3 = gct.c;
                            boolean z7 = objH instanceof fct;
                            if (set2.isEmpty()) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (i2 != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            saveToListItem3.getClass();
                            set2.getClass();
                            diuVar.getClass();
                            ofyVar = ofyVar2;
                            z3 = z;
                            set3 = null;
                            tfj.c(ofyVar2.a(), "SaveToListItemClickHandler", d6e.B("List item ", b120.b(saveToListItem3.b), " clicked"), null, 12);
                            tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Currently viewing list: " + j220Var3, null, 12);
                            saveToListItem4 = saveToListItem3;
                            tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Lists containing this list item: ".concat(CollectionsKt.b0(set2, null, null, null, null, 63)), null, 12);
                            tfj.c(ofyVar.a(), "SaveToListItemClickHandler", d6e.p("Is this list item already in the current list being viewed? ", z2), null, 12);
                            tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Previous save action: " + diuVar, null, 12);
                            tfj tfjVarA5 = ofyVar.a();
                            if (z3) {
                                str = "no";
                            } else {
                                str = "yes";
                            }
                            tfj.c(tfjVarA5, "SaveToListItemClickHandler", "Is this list item already in the most recently saved-to list? ".concat(str), null, 12);
                            to6Var5 = this.f;
                            if (i2 != 0) {
                                long j15 = j220Var3.a;
                                iiuVar2.h = null;
                                iiuVar2.i = null;
                                iiuVar2.j = null;
                                iiuVar2.k = null;
                                iiuVar2.l = null;
                                iiuVar2.m = j3;
                                iiuVar2.n = i2;
                                iiuVar2.q = 5;
                                Continuation continuation6 = null;
                                byte b6 = HttpConstants.CR;
                                g1t g1tVar5 = this.i;
                                ln1.f0(to6Var5, null, null, new wc1(g1tVar5, saveToListItem4, j15, continuation6, b6), 3);
                                ln1.f0(to6Var4, null, null, new ji1((Object) g1tVar5, j15, (Object) saveToListItem4, continuation6, (byte) 21), 3);
                                if (Unit.a != vo6Var) {
                                    j5 = j3;
                                    j3 = j5;
                                    i3 = 12;
                                    z4 = false;
                                    Boolean boolValueOf13 = Boolean.valueOf(z4);
                                    tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                    return boolValueOf13;
                                }
                            } else {
                                cuVar = this.a;
                                if (!z3) {
                                    i3 = 12;
                                    tfj.i(ofyVar.a(), "SaveToListItemClickHandler", "Showing save drawer", null, 12);
                                    cuVar.b(saveToListItem4);
                                    z4 = false;
                                    Boolean boolValueOf14 = Boolean.valueOf(z4);
                                    tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                    return boolValueOf14;
                                }
                                iiuVar2.h = null;
                                iiuVar2.i = null;
                                iiuVar2.j = null;
                                iiuVar2.k = null;
                                iiuVar2.l = null;
                                iiuVar2.m = j3;
                                iiuVar2.n = i2;
                                iiuVar2.q = 6;
                                ln1.f0(to6Var5, null, null, new rs(diuVar, this.h, saveToListItem4, to6Var4, cuVar, null), 3);
                                if (Unit.a != vo6Var) {
                                    j4 = j3;
                                    j3 = j4;
                                    i3 = 12;
                                    z4 = true;
                                    Boolean boolValueOf15 = Boolean.valueOf(z4);
                                    tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                    return boolValueOf15;
                                }
                            }
                        }
                    } else {
                        z = false;
                        if (i2 != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        saveToListItem3.getClass();
                        set2.getClass();
                        diuVar.getClass();
                        ofyVar = ofyVar2;
                        z3 = z;
                        set3 = null;
                        tfj.c(ofyVar2.a(), "SaveToListItemClickHandler", d6e.B("List item ", b120.b(saveToListItem3.b), " clicked"), null, 12);
                        tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Currently viewing list: " + j220Var3, null, 12);
                        saveToListItem4 = saveToListItem3;
                        tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Lists containing this list item: ".concat(CollectionsKt.b0(set2, null, null, null, null, 63)), null, 12);
                        tfj.c(ofyVar.a(), "SaveToListItemClickHandler", d6e.p("Is this list item already in the current list being viewed? ", z2), null, 12);
                        tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Previous save action: " + diuVar, null, 12);
                        tfj tfjVarA6 = ofyVar.a();
                        if (z3) {
                            str = "no";
                        } else {
                            str = "yes";
                        }
                        tfj.c(tfjVarA6, "SaveToListItemClickHandler", "Is this list item already in the most recently saved-to list? ".concat(str), null, 12);
                        to6Var5 = this.f;
                        if (i2 != 0) {
                            long j16 = j220Var3.a;
                            iiuVar2.h = null;
                            iiuVar2.i = null;
                            iiuVar2.j = null;
                            iiuVar2.k = null;
                            iiuVar2.l = null;
                            iiuVar2.m = j3;
                            iiuVar2.n = i2;
                            iiuVar2.q = 5;
                            Continuation continuation7 = null;
                            byte b7 = HttpConstants.CR;
                            g1t g1tVar6 = this.i;
                            ln1.f0(to6Var5, null, null, new wc1(g1tVar6, saveToListItem4, j16, continuation7, b7), 3);
                            ln1.f0(to6Var4, null, null, new ji1((Object) g1tVar6, j16, (Object) saveToListItem4, continuation7, (byte) 21), 3);
                            if (Unit.a != vo6Var) {
                                j5 = j3;
                                j3 = j5;
                                i3 = 12;
                                z4 = false;
                                Boolean boolValueOf16 = Boolean.valueOf(z4);
                                tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                return boolValueOf16;
                            }
                        } else {
                            cuVar = this.a;
                            if (!z3) {
                                i3 = 12;
                                tfj.i(ofyVar.a(), "SaveToListItemClickHandler", "Showing save drawer", null, 12);
                                cuVar.b(saveToListItem4);
                                z4 = false;
                                Boolean boolValueOf17 = Boolean.valueOf(z4);
                                tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                return boolValueOf17;
                            }
                            iiuVar2.h = null;
                            iiuVar2.i = null;
                            iiuVar2.j = null;
                            iiuVar2.k = null;
                            iiuVar2.l = null;
                            iiuVar2.m = j3;
                            iiuVar2.n = i2;
                            iiuVar2.q = 6;
                            ln1.f0(to6Var5, null, null, new rs(diuVar, this.h, saveToListItem4, to6Var4, cuVar, null), 3);
                            if (Unit.a != vo6Var) {
                                j4 = j3;
                                j3 = j4;
                                i3 = 12;
                                z4 = true;
                                Boolean boolValueOf18 = Boolean.valueOf(z4);
                                tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                return boolValueOf18;
                            }
                        }
                    }
                }
                return vo6Var;
            case 3:
                i2 = iiuVar2.n;
                j3 = iiuVar2.m;
                Set set4 = iiuVar2.k;
                j220 j220Var5 = iiuVar2.j;
                to6Var4 = iiuVar2.i;
                SaveToListItem saveToListItem6 = iiuVar2.h;
                hzg.W(obj2);
                continuation = null;
                j220Var3 = j220Var5;
                saveToListItem3 = saveToListItem6;
                set2 = set4;
                diuVar = (diu) obj2;
                if (diuVar instanceof ciu) {
                    ciuVar = (ciu) diuVar;
                } else {
                    ciuVar = continuation;
                }
                if (ciuVar != 0) {
                    j220Var4 = j220Var3;
                    long j17 = ciuVar.b;
                    iiuVar2.h = saveToListItem3;
                    iiuVar2.i = to6Var4;
                    iiuVar2.j = j220Var4;
                    iiuVar2.k = set2;
                    iiuVar2.l = diuVar;
                    iiuVar2.m = j3;
                    iiuVar2.n = i2;
                    iiuVar2.q = 4;
                    objH = ((p320) this.c).h(j17, iiuVar2);
                    if (objH != vo6Var) {
                        j220Var3 = j220Var4;
                        ect ectVar4 = gct.c;
                        boolean z8 = objH instanceof fct;
                        if (set2.isEmpty()) {
                            z = false;
                        } else {
                            z = false;
                        }
                        if (i2 != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        saveToListItem3.getClass();
                        set2.getClass();
                        diuVar.getClass();
                        ofyVar = ofyVar2;
                        z3 = z;
                        set3 = null;
                        tfj.c(ofyVar2.a(), "SaveToListItemClickHandler", d6e.B("List item ", b120.b(saveToListItem3.b), " clicked"), null, 12);
                        tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Currently viewing list: " + j220Var3, null, 12);
                        saveToListItem4 = saveToListItem3;
                        tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Lists containing this list item: ".concat(CollectionsKt.b0(set2, null, null, null, null, 63)), null, 12);
                        tfj.c(ofyVar.a(), "SaveToListItemClickHandler", d6e.p("Is this list item already in the current list being viewed? ", z2), null, 12);
                        tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Previous save action: " + diuVar, null, 12);
                        tfj tfjVarA7 = ofyVar.a();
                        if (z3) {
                            str = "no";
                        } else {
                            str = "yes";
                        }
                        tfj.c(tfjVarA7, "SaveToListItemClickHandler", "Is this list item already in the most recently saved-to list? ".concat(str), null, 12);
                        to6Var5 = this.f;
                        if (i2 != 0) {
                            long j18 = j220Var3.a;
                            iiuVar2.h = null;
                            iiuVar2.i = null;
                            iiuVar2.j = null;
                            iiuVar2.k = null;
                            iiuVar2.l = null;
                            iiuVar2.m = j3;
                            iiuVar2.n = i2;
                            iiuVar2.q = 5;
                            Continuation continuation8 = null;
                            byte b8 = HttpConstants.CR;
                            g1t g1tVar7 = this.i;
                            ln1.f0(to6Var5, null, null, new wc1(g1tVar7, saveToListItem4, j18, continuation8, b8), 3);
                            ln1.f0(to6Var4, null, null, new ji1((Object) g1tVar7, j18, (Object) saveToListItem4, continuation8, (byte) 21), 3);
                            if (Unit.a != vo6Var) {
                                j5 = j3;
                                j3 = j5;
                                i3 = 12;
                                z4 = false;
                                Boolean boolValueOf19 = Boolean.valueOf(z4);
                                tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                return boolValueOf19;
                            }
                        } else {
                            cuVar = this.a;
                            if (!z3) {
                                i3 = 12;
                                tfj.i(ofyVar.a(), "SaveToListItemClickHandler", "Showing save drawer", null, 12);
                                cuVar.b(saveToListItem4);
                                z4 = false;
                                Boolean boolValueOf110 = Boolean.valueOf(z4);
                                tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                return boolValueOf110;
                            }
                            iiuVar2.h = null;
                            iiuVar2.i = null;
                            iiuVar2.j = null;
                            iiuVar2.k = null;
                            iiuVar2.l = null;
                            iiuVar2.m = j3;
                            iiuVar2.n = i2;
                            iiuVar2.q = 6;
                            ln1.f0(to6Var5, null, null, new rs(diuVar, this.h, saveToListItem4, to6Var4, cuVar, null), 3);
                            if (Unit.a != vo6Var) {
                                j4 = j3;
                                j3 = j4;
                                i3 = 12;
                                z4 = true;
                                Boolean boolValueOf111 = Boolean.valueOf(z4);
                                tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                                return boolValueOf111;
                            }
                        }
                    }
                } else {
                    z = false;
                    if (i2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    saveToListItem3.getClass();
                    set2.getClass();
                    diuVar.getClass();
                    ofyVar = ofyVar2;
                    z3 = z;
                    set3 = null;
                    tfj.c(ofyVar2.a(), "SaveToListItemClickHandler", d6e.B("List item ", b120.b(saveToListItem3.b), " clicked"), null, 12);
                    tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Currently viewing list: " + j220Var3, null, 12);
                    saveToListItem4 = saveToListItem3;
                    tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Lists containing this list item: ".concat(CollectionsKt.b0(set2, null, null, null, null, 63)), null, 12);
                    tfj.c(ofyVar.a(), "SaveToListItemClickHandler", d6e.p("Is this list item already in the current list being viewed? ", z2), null, 12);
                    tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Previous save action: " + diuVar, null, 12);
                    tfj tfjVarA8 = ofyVar.a();
                    if (z3) {
                        str = "no";
                    } else {
                        str = "yes";
                    }
                    tfj.c(tfjVarA8, "SaveToListItemClickHandler", "Is this list item already in the most recently saved-to list? ".concat(str), null, 12);
                    to6Var5 = this.f;
                    if (i2 != 0) {
                        long j19 = j220Var3.a;
                        iiuVar2.h = null;
                        iiuVar2.i = null;
                        iiuVar2.j = null;
                        iiuVar2.k = null;
                        iiuVar2.l = null;
                        iiuVar2.m = j3;
                        iiuVar2.n = i2;
                        iiuVar2.q = 5;
                        Continuation continuation9 = null;
                        byte b9 = HttpConstants.CR;
                        g1t g1tVar8 = this.i;
                        ln1.f0(to6Var5, null, null, new wc1(g1tVar8, saveToListItem4, j19, continuation9, b9), 3);
                        ln1.f0(to6Var4, null, null, new ji1((Object) g1tVar8, j19, (Object) saveToListItem4, continuation9, (byte) 21), 3);
                        if (Unit.a != vo6Var) {
                            j5 = j3;
                            j3 = j5;
                            i3 = 12;
                            z4 = false;
                            Boolean boolValueOf112 = Boolean.valueOf(z4);
                            tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                            return boolValueOf112;
                        }
                    } else {
                        cuVar = this.a;
                        if (!z3) {
                            i3 = 12;
                            tfj.i(ofyVar.a(), "SaveToListItemClickHandler", "Showing save drawer", null, 12);
                            cuVar.b(saveToListItem4);
                            z4 = false;
                            Boolean boolValueOf113 = Boolean.valueOf(z4);
                            tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                            return boolValueOf113;
                        }
                        iiuVar2.h = null;
                        iiuVar2.i = null;
                        iiuVar2.j = null;
                        iiuVar2.k = null;
                        iiuVar2.l = null;
                        iiuVar2.m = j3;
                        iiuVar2.n = i2;
                        iiuVar2.q = 6;
                        ln1.f0(to6Var5, null, null, new rs(diuVar, this.h, saveToListItem4, to6Var4, cuVar, null), 3);
                        if (Unit.a != vo6Var) {
                            j4 = j3;
                            j3 = j4;
                            i3 = 12;
                            z4 = true;
                            Boolean boolValueOf114 = Boolean.valueOf(z4);
                            tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                            return boolValueOf114;
                        }
                    }
                }
                return vo6Var;
            case 4:
                i2 = iiuVar2.n;
                j3 = iiuVar2.m;
                diuVar = iiuVar2.l;
                set2 = iiuVar2.k;
                j220Var3 = iiuVar2.j;
                to6Var4 = iiuVar2.i;
                saveToListItem3 = iiuVar2.h;
                hzg.W(obj2);
                objH = ((gct) obj2).b;
                ect ectVar5 = gct.c;
                boolean z9 = objH instanceof fct;
                if (set2.isEmpty()) {
                    z = false;
                } else {
                    z = false;
                }
                if (i2 != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                saveToListItem3.getClass();
                set2.getClass();
                diuVar.getClass();
                ofyVar = ofyVar2;
                z3 = z;
                set3 = null;
                tfj.c(ofyVar2.a(), "SaveToListItemClickHandler", d6e.B("List item ", b120.b(saveToListItem3.b), " clicked"), null, 12);
                tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Currently viewing list: " + j220Var3, null, 12);
                saveToListItem4 = saveToListItem3;
                tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Lists containing this list item: ".concat(CollectionsKt.b0(set2, null, null, null, null, 63)), null, 12);
                tfj.c(ofyVar.a(), "SaveToListItemClickHandler", d6e.p("Is this list item already in the current list being viewed? ", z2), null, 12);
                tfj.c(ofyVar.a(), "SaveToListItemClickHandler", "Previous save action: " + diuVar, null, 12);
                tfj tfjVarA9 = ofyVar.a();
                if (z3) {
                    str = "no";
                } else {
                    str = "yes";
                }
                tfj.c(tfjVarA9, "SaveToListItemClickHandler", "Is this list item already in the most recently saved-to list? ".concat(str), null, 12);
                to6Var5 = this.f;
                if (i2 != 0) {
                    long j110 = j220Var3.a;
                    iiuVar2.h = null;
                    iiuVar2.i = null;
                    iiuVar2.j = null;
                    iiuVar2.k = null;
                    iiuVar2.l = null;
                    iiuVar2.m = j3;
                    iiuVar2.n = i2;
                    iiuVar2.q = 5;
                    Continuation continuation10 = null;
                    byte b10 = HttpConstants.CR;
                    g1t g1tVar9 = this.i;
                    ln1.f0(to6Var5, null, null, new wc1(g1tVar9, saveToListItem4, j110, continuation10, b10), 3);
                    ln1.f0(to6Var4, null, null, new ji1((Object) g1tVar9, j110, (Object) saveToListItem4, continuation10, (byte) 21), 3);
                    if (Unit.a != vo6Var) {
                        j5 = j3;
                        j3 = j5;
                        i3 = 12;
                        z4 = false;
                        Boolean boolValueOf115 = Boolean.valueOf(z4);
                        tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                        return boolValueOf115;
                    }
                } else {
                    cuVar = this.a;
                    if (!z3) {
                        i3 = 12;
                        tfj.i(ofyVar.a(), "SaveToListItemClickHandler", "Showing save drawer", null, 12);
                        cuVar.b(saveToListItem4);
                        z4 = false;
                        Boolean boolValueOf116 = Boolean.valueOf(z4);
                        tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                        return boolValueOf116;
                    }
                    iiuVar2.h = null;
                    iiuVar2.i = null;
                    iiuVar2.j = null;
                    iiuVar2.k = null;
                    iiuVar2.l = null;
                    iiuVar2.m = j3;
                    iiuVar2.n = i2;
                    iiuVar2.q = 6;
                    ln1.f0(to6Var5, null, null, new rs(diuVar, this.h, saveToListItem4, to6Var4, cuVar, null), 3);
                    if (Unit.a != vo6Var) {
                        j4 = j3;
                        j3 = j4;
                        i3 = 12;
                        z4 = true;
                        Boolean boolValueOf117 = Boolean.valueOf(z4);
                        tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                        return boolValueOf117;
                    }
                }
                return vo6Var;
            case 5:
                j5 = iiuVar2.m;
                Set set5 = iiuVar2.k;
                hzg.W(obj2);
                ofyVar = ofyVar2;
                set3 = null;
                j3 = j5;
                i3 = 12;
                z4 = false;
                Boolean boolValueOf118 = Boolean.valueOf(z4);
                tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                return boolValueOf118;
            case 6:
                j4 = iiuVar2.m;
                Set set6 = iiuVar2.k;
                hzg.W(obj2);
                ofyVar = ofyVar2;
                set3 = null;
                j3 = j4;
                i3 = 12;
                z4 = true;
                Boolean boolValueOf119 = Boolean.valueOf(z4);
                tfj.i(ofyVar.a(), "SaveToListItemClickHandler", d6e.j(SystemClock.elapsedRealtime() - j3, "Total time to decide outcome for list item tap: ", " ms"), set3, i3);
                return boolValueOf119;
            default:
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
