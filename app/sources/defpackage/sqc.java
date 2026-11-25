package defpackage;

import ch.qos.logback.classic.Level;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sqc {
    public final o220 a;
    public final ti00 b;
    public final zfk c;
    public final s9 d;

    public sqc(o220 o220Var, ti00 ti00Var, zfk zfkVar, s9 s9Var) {
        o220Var.getClass();
        ti00Var.getClass();
        s9Var.getClass();
        this.a = o220Var;
        this.b = ti00Var;
        this.c = zfkVar;
        this.d = s9Var;
    }

    public static b40 a(g120 g120Var, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        b40 b40Var;
        long jA = g120Var.a();
        Long lValueOf = Long.valueOf(jA);
        if (jA <= 0) {
            lValueOf = null;
        }
        if (lValueOf != null && (b40Var = (b40) linkedHashMap.get(Long.valueOf(lValueOf.longValue()))) != null) {
            return b40Var;
        }
        long jB = g120Var.b();
        Long lValueOf2 = Long.valueOf(jB);
        if (jB <= 0) {
            lValueOf2 = null;
        }
        if (lValueOf2 != null) {
            return (b40) linkedHashMap2.get(Long.valueOf(lValueOf2.longValue()));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00af A[Catch: all -> 0x01c5, LOOP:3: B:37:0x00a9->B:39:0x00af, LOOP_END, TryCatch #0 {all -> 0x01c5, blocks: (B:14:0x003c, B:44:0x00dc, B:47:0x00ec, B:48:0x00f5, B:50:0x00fb, B:51:0x010f, B:55:0x011d, B:56:0x0126, B:58:0x012c, B:59:0x0140, B:60:0x0155, B:62:0x015b, B:66:0x0173, B:68:0x017c, B:79:0x01b3, B:70:0x0184, B:71:0x0189, B:72:0x018a, B:74:0x0193, B:75:0x019a, B:77:0x01ab, B:81:0x01ba, B:19:0x004f, B:33:0x0093, B:36:0x00a0, B:37:0x00a9, B:39:0x00af, B:40:0x00c4, B:23:0x005b, B:29:0x0075, B:26:0x0066), top: B:86:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fb A[Catch: all -> 0x01c5, LOOP:0: B:48:0x00f5->B:50:0x00fb, LOOP_END, TryCatch #0 {all -> 0x01c5, blocks: (B:14:0x003c, B:44:0x00dc, B:47:0x00ec, B:48:0x00f5, B:50:0x00fb, B:51:0x010f, B:55:0x011d, B:56:0x0126, B:58:0x012c, B:59:0x0140, B:60:0x0155, B:62:0x015b, B:66:0x0173, B:68:0x017c, B:79:0x01b3, B:70:0x0184, B:71:0x0189, B:72:0x018a, B:74:0x0193, B:75:0x019a, B:77:0x01ab, B:81:0x01ba, B:19:0x004f, B:33:0x0093, B:36:0x00a0, B:37:0x00a9, B:39:0x00af, B:40:0x00c4, B:23:0x005b, B:29:0x0075, B:26:0x0066), top: B:86:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:53:0x011b  */
    /* JADX WARN: Code duplicated, block: B:54:0x011c  */
    /* JADX WARN: Code duplicated, block: B:58:0x012c A[Catch: all -> 0x01c5, LOOP:1: B:56:0x0126->B:58:0x012c, LOOP_END, TryCatch #0 {all -> 0x01c5, blocks: (B:14:0x003c, B:44:0x00dc, B:47:0x00ec, B:48:0x00f5, B:50:0x00fb, B:51:0x010f, B:55:0x011d, B:56:0x0126, B:58:0x012c, B:59:0x0140, B:60:0x0155, B:62:0x015b, B:66:0x0173, B:68:0x017c, B:79:0x01b3, B:70:0x0184, B:71:0x0189, B:72:0x018a, B:74:0x0193, B:75:0x019a, B:77:0x01ab, B:81:0x01ba, B:19:0x004f, B:33:0x0093, B:36:0x00a0, B:37:0x00a9, B:39:0x00af, B:40:0x00c4, B:23:0x005b, B:29:0x0075, B:26:0x0066), top: B:86:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:62:0x015b A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:14:0x003c, B:44:0x00dc, B:47:0x00ec, B:48:0x00f5, B:50:0x00fb, B:51:0x010f, B:55:0x011d, B:56:0x0126, B:58:0x012c, B:59:0x0140, B:60:0x0155, B:62:0x015b, B:66:0x0173, B:68:0x017c, B:79:0x01b3, B:70:0x0184, B:71:0x0189, B:72:0x018a, B:74:0x0193, B:75:0x019a, B:77:0x01ab, B:81:0x01ba, B:19:0x004f, B:33:0x0093, B:36:0x00a0, B:37:0x00a9, B:39:0x00af, B:40:0x00c4, B:23:0x005b, B:29:0x0075, B:26:0x0066), top: B:86:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:64:0x016f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0171 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0173 A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:14:0x003c, B:44:0x00dc, B:47:0x00ec, B:48:0x00f5, B:50:0x00fb, B:51:0x010f, B:55:0x011d, B:56:0x0126, B:58:0x012c, B:59:0x0140, B:60:0x0155, B:62:0x015b, B:66:0x0173, B:68:0x017c, B:79:0x01b3, B:70:0x0184, B:71:0x0189, B:72:0x018a, B:74:0x0193, B:75:0x019a, B:77:0x01ab, B:81:0x01ba, B:19:0x004f, B:33:0x0093, B:36:0x00a0, B:37:0x00a9, B:39:0x00af, B:40:0x00c4, B:23:0x005b, B:29:0x0075, B:26:0x0066), top: B:86:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:68:0x017c A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:14:0x003c, B:44:0x00dc, B:47:0x00ec, B:48:0x00f5, B:50:0x00fb, B:51:0x010f, B:55:0x011d, B:56:0x0126, B:58:0x012c, B:59:0x0140, B:60:0x0155, B:62:0x015b, B:66:0x0173, B:68:0x017c, B:79:0x01b3, B:70:0x0184, B:71:0x0189, B:72:0x018a, B:74:0x0193, B:75:0x019a, B:77:0x01ab, B:81:0x01ba, B:19:0x004f, B:33:0x0093, B:36:0x00a0, B:37:0x00a9, B:39:0x00af, B:40:0x00c4, B:23:0x005b, B:29:0x0075, B:26:0x0066), top: B:86:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0182  */
    /* JADX WARN: Code duplicated, block: B:72:0x018a A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:14:0x003c, B:44:0x00dc, B:47:0x00ec, B:48:0x00f5, B:50:0x00fb, B:51:0x010f, B:55:0x011d, B:56:0x0126, B:58:0x012c, B:59:0x0140, B:60:0x0155, B:62:0x015b, B:66:0x0173, B:68:0x017c, B:79:0x01b3, B:70:0x0184, B:71:0x0189, B:72:0x018a, B:74:0x0193, B:75:0x019a, B:77:0x01ab, B:81:0x01ba, B:19:0x004f, B:33:0x0093, B:36:0x00a0, B:37:0x00a9, B:39:0x00af, B:40:0x00c4, B:23:0x005b, B:29:0x0075, B:26:0x0066), top: B:86:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0193 A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:14:0x003c, B:44:0x00dc, B:47:0x00ec, B:48:0x00f5, B:50:0x00fb, B:51:0x010f, B:55:0x011d, B:56:0x0126, B:58:0x012c, B:59:0x0140, B:60:0x0155, B:62:0x015b, B:66:0x0173, B:68:0x017c, B:79:0x01b3, B:70:0x0184, B:71:0x0189, B:72:0x018a, B:74:0x0193, B:75:0x019a, B:77:0x01ab, B:81:0x01ba, B:19:0x004f, B:33:0x0093, B:36:0x00a0, B:37:0x00a9, B:39:0x00af, B:40:0x00c4, B:23:0x005b, B:29:0x0075, B:26:0x0066), top: B:86:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:75:0x019a A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:14:0x003c, B:44:0x00dc, B:47:0x00ec, B:48:0x00f5, B:50:0x00fb, B:51:0x010f, B:55:0x011d, B:56:0x0126, B:58:0x012c, B:59:0x0140, B:60:0x0155, B:62:0x015b, B:66:0x0173, B:68:0x017c, B:79:0x01b3, B:70:0x0184, B:71:0x0189, B:72:0x018a, B:74:0x0193, B:75:0x019a, B:77:0x01ab, B:81:0x01ba, B:19:0x004f, B:33:0x0093, B:36:0x00a0, B:37:0x00a9, B:39:0x00af, B:40:0x00c4, B:23:0x005b, B:29:0x0075, B:26:0x0066), top: B:86:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01ab A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:14:0x003c, B:44:0x00dc, B:47:0x00ec, B:48:0x00f5, B:50:0x00fb, B:51:0x010f, B:55:0x011d, B:56:0x0126, B:58:0x012c, B:59:0x0140, B:60:0x0155, B:62:0x015b, B:66:0x0173, B:68:0x017c, B:79:0x01b3, B:70:0x0184, B:71:0x0189, B:72:0x018a, B:74:0x0193, B:75:0x019a, B:77:0x01ab, B:81:0x01ba, B:19:0x004f, B:33:0x0093, B:36:0x00a0, B:37:0x00a9, B:39:0x00af, B:40:0x00c4, B:23:0x005b, B:29:0x0075, B:26:0x0066), top: B:86:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01b3 A[Catch: all -> 0x01c5, TryCatch #0 {all -> 0x01c5, blocks: (B:14:0x003c, B:44:0x00dc, B:47:0x00ec, B:48:0x00f5, B:50:0x00fb, B:51:0x010f, B:55:0x011d, B:56:0x0126, B:58:0x012c, B:59:0x0140, B:60:0x0155, B:62:0x015b, B:66:0x0173, B:68:0x017c, B:79:0x01b3, B:70:0x0184, B:71:0x0189, B:72:0x018a, B:74:0x0193, B:75:0x019a, B:77:0x01ab, B:81:0x01ba, B:19:0x004f, B:33:0x0093, B:36:0x00a0, B:37:0x00a9, B:39:0x00af, B:40:0x00c4, B:23:0x005b, B:29:0x0075, B:26:0x0066), top: B:86:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:89:0x0184 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x01b6 A[SYNTHETIC] */
    public final Object b(sji sjiVar, yk6 yk6Var) {
        oqc oqcVar;
        Object objC;
        List list;
        i020 i020Var;
        List list2;
        int iA;
        LinkedHashMap linkedHashMap;
        sqc sqcVar;
        i020 i020Var2;
        List list3;
        LinkedHashMap linkedHashMap2;
        int iA2;
        LinkedHashMap linkedHashMap3;
        int iA3;
        LinkedHashMap linkedHashMap4;
        sqc sqcVar2;
        ArrayList arrayList;
        int i;
        t60 t60Var;
        Object njiVar;
        b40 b40VarA;
        b40 b40VarA2;
        sqc sqcVar3 = this;
        if (yk6Var instanceof oqc) {
            oqcVar = (oqc) yk6Var;
            int i2 = oqcVar.n;
            if ((i2 & Level.ALL_INT) != 0) {
                oqcVar.n = i2 - Level.ALL_INT;
            } else {
                oqcVar = new oqc(sqcVar3, yk6Var);
            }
        } else {
            oqcVar = new oqc(sqcVar3, yk6Var);
        }
        Object objD = oqcVar.l;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = oqcVar.n;
        int i4 = 16;
        int i5 = 3;
        int i6 = 2;
        int i7 = 1;
        try {
            if (i3 == 0) {
                hzg.W(objD);
                ect ectVar = gct.c;
                oqcVar.h = sqcVar3;
                oqcVar.n = 1;
                objC = sqcVar3.c(sjiVar, oqcVar);
                if (objC == obj) {
                }
                return obj;
            }
            if (i3 == 1) {
                sqcVar3 = oqcVar.h;
                hzg.W(objD);
                objC = ((gct) objD).b;
            } else {
                if (i3 == 2) {
                    i020 i020Var3 = oqcVar.j;
                    List list4 = oqcVar.i;
                    sqc sqcVar4 = oqcVar.h;
                    hzg.W(objD);
                    list = list4;
                    i020Var = i020Var3;
                    sqcVar3 = sqcVar4;
                    list2 = list;
                    Iterable iterable = (Iterable) objD;
                    iA = rjk.a(jz4.q(10, iterable));
                    if (iA < 16) {
                        iA = 16;
                    }
                    linkedHashMap = new LinkedHashMap(iA);
                    for (Object obj2 : iterable) {
                        linkedHashMap.put(new Long(((t60) obj2).f.b), obj2);
                    }
                    oqcVar.h = sqcVar3;
                    oqcVar.i = list2;
                    oqcVar.j = i020Var;
                    oqcVar.k = linkedHashMap;
                    oqcVar.n = 3;
                    objD = sqcVar3.d(list2, oqcVar);
                    if (objD != obj) {
                        sqcVar = sqcVar3;
                        i020Var2 = i020Var;
                        list3 = list2;
                        linkedHashMap2 = linkedHashMap;
                    }
                    return obj;
                }
                if (i3 != 3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                linkedHashMap2 = oqcVar.k;
                i020Var2 = oqcVar.j;
                list3 = oqcVar.i;
                sqcVar = oqcVar.h;
                hzg.W(objD);
            }
            List list5 = (List) objD;
            List list6 = list5;
            iA2 = rjk.a(jz4.q(10, list6));
            if (iA2 < 16) {
                iA2 = 16;
            }
            linkedHashMap3 = new LinkedHashMap(iA2);
            for (Object obj3 : list6) {
                linkedHashMap3.put(new Long(((b40) obj3).getRemoteId()), obj3);
            }
            List list7 = list5;
            iA3 = rjk.a(jz4.q(10, list7));
            if (iA3 < 16) {
                i4 = iA3;
            }
            linkedHashMap4 = new LinkedHashMap(i4);
            for (Object obj4 : list7) {
                linkedHashMap4.put(new Long(((b40) obj4).getLocalId()), obj4);
            }
            sqcVar2 = sqcVar;
            String str = i020Var2.d;
            String str2 = i020Var2.e;
            long j = i020Var2.j;
            boolean z = i020Var2.i;
            List<g120> list8 = list3;
            arrayList = new ArrayList();
            for (g120 g120Var : list8) {
                i = nqc.a[g120Var.getType().ordinal()];
                if (i != i7) {
                    t60Var = (t60) linkedHashMap2.get(new Long(g120Var.a()));
                    if (t60Var != null) {
                        njiVar = new nji(g120Var, t60Var);
                    } else {
                        njiVar = null;
                    }
                } else if (i != i6) {
                    sqcVar2.getClass();
                    b40VarA = a(g120Var, linkedHashMap3, linkedHashMap4);
                    if (b40VarA != null) {
                        njiVar = new lji(g120Var, b40VarA);
                    } else {
                        njiVar = null;
                    }
                } else {
                    if (i == i5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    sqcVar2.getClass();
                    b40VarA2 = a(g120Var, linkedHashMap3, linkedHashMap4);
                    if (b40VarA2 != null) {
                        njiVar = new mji(g120Var, b40VarA2);
                    } else {
                        njiVar = null;
                    }
                }
                if (njiVar != null) {
                    arrayList.add(njiVar);
                }
                i5 = 3;
                i6 = 2;
                i7 = 1;
            }
            k89 k89Var = new k89(str, str2, arrayList, j, z);
            ect ectVar2 = gct.c;
            return k89Var;
            hzg.W(objC);
            i020 i020Var4 = (i020) objC;
            List list9 = i020Var4.k;
            oqcVar.h = sqcVar3;
            oqcVar.i = list9;
            oqcVar.j = i020Var4;
            oqcVar.n = 2;
            Object objE = sqcVar3.e(list9, oqcVar);
            if (objE != obj) {
                list = list9;
                i020Var = i020Var4;
                objD = objE;
                list2 = list;
                Iterable iterable2 = (Iterable) objD;
                iA = rjk.a(jz4.q(10, iterable2));
                if (iA < 16) {
                    iA = 16;
                }
                linkedHashMap = new LinkedHashMap(iA);
                while (r1.hasNext()) {
                    linkedHashMap.put(new Long(((t60) obj2).f.b), obj2);
                }
                oqcVar.h = sqcVar3;
                oqcVar.i = list2;
                oqcVar.j = i020Var;
                oqcVar.k = linkedHashMap;
                oqcVar.n = 3;
                objD = sqcVar3.d(list2, oqcVar);
                if (objD != obj) {
                    sqcVar = sqcVar3;
                    i020Var2 = i020Var;
                    list3 = list2;
                    linkedHashMap2 = linkedHashMap;
                    List list10 = (List) objD;
                    List list11 = list10;
                    iA2 = rjk.a(jz4.q(10, list11));
                    if (iA2 < 16) {
                        iA2 = 16;
                    }
                    linkedHashMap3 = new LinkedHashMap(iA2);
                    while (r10.hasNext()) {
                        linkedHashMap3.put(new Long(((b40) obj3).getRemoteId()), obj3);
                    }
                    List list12 = list10;
                    iA3 = rjk.a(jz4.q(10, list12));
                    if (iA3 < 16) {
                        i4 = iA3;
                    }
                    linkedHashMap4 = new LinkedHashMap(i4);
                    while (r1.hasNext()) {
                        linkedHashMap4.put(new Long(((b40) obj4).getLocalId()), obj4);
                    }
                    sqcVar2 = sqcVar;
                    String str3 = i020Var2.d;
                    String str4 = i020Var2.e;
                    long j2 = i020Var2.j;
                    boolean z2 = i020Var2.i;
                    List<g120> list13 = list3;
                    arrayList = new ArrayList();
                    while (r13.hasNext()) {
                        i = nqc.a[g120Var.getType().ordinal()];
                        if (i != i7) {
                            t60Var = (t60) linkedHashMap2.get(new Long(g120Var.a()));
                            if (t60Var != null) {
                                njiVar = new nji(g120Var, t60Var);
                            } else {
                                njiVar = null;
                            }
                        } else if (i != i6) {
                            sqcVar2.getClass();
                            b40VarA = a(g120Var, linkedHashMap3, linkedHashMap4);
                            if (b40VarA != null) {
                                njiVar = new lji(g120Var, b40VarA);
                            } else {
                                njiVar = null;
                            }
                        } else {
                            if (i == i5) {
                                throw new NoWhenBranchMatchedException();
                            }
                            sqcVar2.getClass();
                            b40VarA2 = a(g120Var, linkedHashMap3, linkedHashMap4);
                            if (b40VarA2 != null) {
                                njiVar = new mji(g120Var, b40VarA2);
                            } else {
                                njiVar = null;
                            }
                        }
                        if (njiVar != null) {
                            arrayList.add(njiVar);
                        }
                        i5 = 3;
                        i6 = 2;
                        i7 = 1;
                    }
                    k89 k89Var2 = new k89(str3, str4, arrayList, j2, z2);
                    ect ectVar3 = gct.c;
                    return k89Var2;
                }
            }
            return obj;
        } catch (Throwable th) {
            ect ectVar4 = gct.c;
            return new fct(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        if (r12 == r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c0, code lost:
    
        if (r12 == r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00dc, code lost:
    
        if (r12 == r0) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.sji r13, defpackage.yk6 r14) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sqc.c(sji, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:46:0x0104  */
    /* JADX WARN: Code duplicated, block: B:47:0x0109  */
    /* JADX WARN: Code duplicated, block: B:49:0x0111  */
    /* JADX WARN: Code duplicated, block: B:51:0x0114  */
    /* JADX WARN: Code duplicated, block: B:52:0x0118  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00fa -> B:44:0x00fb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable d(java.util.List r13, defpackage.yk6 r14) {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sqc.d(java.util.List, yk6):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable e(List list, yk6 yk6Var) {
        rqc rqcVar;
        if (yk6Var instanceof rqc) {
            rqcVar = (rqc) yk6Var;
            int i = rqcVar.j;
            if ((i & Level.ALL_INT) != 0) {
                rqcVar.j = i - Level.ALL_INT;
            } else {
                rqcVar = new rqc(this, yk6Var);
            }
        } else {
            rqcVar = new rqc(this, yk6Var);
        }
        Object objD = rqcVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = rqcVar.j;
        if (i2 == 0) {
            hzg.W(objD);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((g120) obj).getType() == x120.Trail) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Long l = new Long(((g120) it.next()).a());
                if (l.longValue() <= 0) {
                    l = null;
                }
                v30 v30Var = l != null ? new v30(l.longValue()) : null;
                if (v30Var != null) {
                    arrayList2.add(v30Var);
                }
            }
            List listM0 = CollectionsKt.M0(CollectionsKt.P0(arrayList2));
            if (listM0.isEmpty()) {
                return y9a.b;
            }
            zh00 zh00Var = new zh00(listM0, oxe.ListWorker, 4);
            rqcVar.j = 1;
            objD = this.b.d(zh00Var, rqcVar);
            if (objD == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objD);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = ((Iterable) objD).iterator();
        while (it2.hasNext()) {
            t60 t60VarO = aij.O((xkz) it2.next());
            if (t60VarO != null) {
                arrayList3.add(t60VarO);
            }
        }
        return arrayList3;
    }
}
