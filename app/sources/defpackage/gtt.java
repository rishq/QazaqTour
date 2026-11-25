package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class gtt implements xst {
    public final ost a;
    public final wsc b;
    public final ssc c;
    public final m7j d;
    public final b7j e;
    public final pyx f;
    public final tgt g;
    public final jft h;
    public final io6 i;

    public gtt(ost ostVar, wsc wscVar, ssc sscVar, m7j m7jVar, b7j b7jVar, pyx pyxVar, tgt tgtVar, jft jftVar, io6 io6Var) {
        ostVar.getClass();
        wscVar.getClass();
        sscVar.getClass();
        m7jVar.getClass();
        b7jVar.getClass();
        pyxVar.getClass();
        tgtVar.getClass();
        jftVar.getClass();
        io6Var.getClass();
        this.a = ostVar;
        this.b = wscVar;
        this.c = sscVar;
        this.d = m7jVar;
        this.e = b7jVar;
        this.f = pyxVar;
        this.g = tgtVar;
        this.h = jftVar;
        this.i = io6Var;
    }

    public static ef9 g(ff9 ff9Var) {
        String display;
        String uid = ff9Var.getUid();
        if (uid == null || (display = ff9Var.getDisplay()) == null) {
            return null;
        }
        return new ef9(uid, display);
    }

    public static zi00 h(oht ohtVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        List strenuous;
        List hard;
        List moderate;
        List easy;
        jf9 difficultyChips = ohtVar.getDifficultyChips();
        if (difficultyChips == null || (easy = difficultyChips.getEasy()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            Iterator it = easy.iterator();
            while (it.hasNext()) {
                ef9 ef9VarG = g((ff9) it.next());
                if (ef9VarG != null) {
                    arrayList.add(ef9VarG);
                }
            }
        }
        jf9 difficultyChips2 = ohtVar.getDifficultyChips();
        if (difficultyChips2 == null || (moderate = difficultyChips2.getModerate()) == null) {
            arrayList2 = null;
        } else {
            arrayList2 = new ArrayList();
            Iterator it2 = moderate.iterator();
            while (it2.hasNext()) {
                ef9 ef9VarG2 = g((ff9) it2.next());
                if (ef9VarG2 != null) {
                    arrayList2.add(ef9VarG2);
                }
            }
        }
        jf9 difficultyChips3 = ohtVar.getDifficultyChips();
        if (difficultyChips3 == null || (hard = difficultyChips3.getHard()) == null) {
            arrayList3 = null;
        } else {
            arrayList3 = new ArrayList();
            Iterator it3 = hard.iterator();
            while (it3.hasNext()) {
                ef9 ef9VarG3 = g((ff9) it3.next());
                if (ef9VarG3 != null) {
                    arrayList3.add(ef9VarG3);
                }
            }
        }
        jf9 difficultyChips4 = ohtVar.getDifficultyChips();
        if (difficultyChips4 == null || (strenuous = difficultyChips4.getStrenuous()) == null) {
            arrayList4 = null;
        } else {
            arrayList4 = new ArrayList();
            Iterator it4 = strenuous.iterator();
            while (it4.hasNext()) {
                ef9 ef9VarG4 = g((ff9) it4.next());
                if (ef9VarG4 != null) {
                    arrayList4.add(ef9VarG4);
                }
            }
        }
        if9 if9Var = new if9(arrayList, arrayList2, arrayList3, arrayList4);
        get review = ohtVar.getReview();
        return new zi00(review != null ? new ag9(review.getDifficulty(), review.getDifficultyChipUids()) : null, if9Var);
    }

    public static lht i(mht mhtVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        List listA = mhtVar.getEasy();
        ArrayList arrayList4 = null;
        if (listA != null) {
            arrayList = new ArrayList();
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                ef9 ef9VarG = g((ff9) it.next());
                if (ef9VarG != null) {
                    arrayList.add(ef9VarG);
                }
            }
        } else {
            arrayList = null;
        }
        List listC = mhtVar.getModerate();
        if (listC != null) {
            arrayList2 = new ArrayList();
            Iterator it2 = listC.iterator();
            while (it2.hasNext()) {
                ef9 ef9VarG2 = g((ff9) it2.next());
                if (ef9VarG2 != null) {
                    arrayList2.add(ef9VarG2);
                }
            }
        } else {
            arrayList2 = null;
        }
        List listB = mhtVar.getHard();
        if (listB != null) {
            arrayList3 = new ArrayList();
            Iterator it3 = listB.iterator();
            while (it3.hasNext()) {
                ef9 ef9VarG3 = g((ff9) it3.next());
                if (ef9VarG3 != null) {
                    arrayList3.add(ef9VarG3);
                }
            }
        } else {
            arrayList3 = null;
        }
        List listD = mhtVar.getStrenuous();
        if (listD != null) {
            arrayList4 = new ArrayList();
            Iterator it4 = listD.iterator();
            while (it4.hasNext()) {
                ef9 ef9VarG4 = g((ff9) it4.next());
                if (ef9VarG4 != null) {
                    arrayList4.add(ef9VarG4);
                }
            }
        }
        return new lht(new if9(arrayList, arrayList2, arrayList3, arrayList4));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object b(long j, String str, int i, int i2, yk6 yk6Var) {
        yst ystVar;
        List listA;
        if (yk6Var instanceof yst) {
            ystVar = (yst) yk6Var;
            int i3 = ystVar.j;
            if ((i3 & Level.ALL_INT) != 0) {
                ystVar.j = i3 - Level.ALL_INT;
            } else {
                ystVar = new yst(this, yk6Var);
            }
        } else {
            ystVar = new yst(this, yk6Var);
        }
        Object objA = ystVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = ystVar.j;
        if (i4 == 0) {
            hzg.W(objA);
            zzs zzsVar = new zzs(j, str, i, i2, null, null, null, null, null, null, 1024);
            ystVar.j = 1;
            objA = this.b.a(zzsVar, ystVar);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objA);
        }
        yzs yzsVar = (yzs) ((pyi) objA).b();
        if (yzsVar != null && (listA = yzsVar.a()) != null) {
            this.g.b(listA);
        }
        return objA;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(long j, yk6 yk6Var) {
        zst zstVar;
        if (yk6Var instanceof zst) {
            zstVar = (zst) yk6Var;
            int i = zstVar.j;
            if ((i & Level.ALL_INT) != 0) {
                zstVar.j = i - Level.ALL_INT;
            } else {
                zstVar = new zst(this, yk6Var);
            }
        } else {
            zstVar = new zst(this, yk6Var);
        }
        Object objF = zstVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = zstVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objF);
                ost ostVar = this.a;
                zstVar.j = 1;
                objF = ostVar.f(j, zstVar);
                if (objF == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objF);
            }
            return new oyi(((wpt) objF).getReviewSummary());
        } catch (Exception e) {
            return new lyi(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(yk6 yk6Var) {
        att attVar;
        if (yk6Var instanceof att) {
            attVar = (att) yk6Var;
            int i = attVar.j;
            if ((i & Level.ALL_INT) != 0) {
                attVar.j = i - Level.ALL_INT;
            } else {
                attVar = new att(this, yk6Var);
            }
        } else {
            attVar = new att(this, yk6Var);
        }
        Object objH = attVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = attVar.j;
        try {
            if (i2 == 0) {
                hzg.W(objH);
                ost ostVar = this.a;
                attVar.j = 1;
                objH = ostVar.h(attVar);
                if (objH == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objH);
            }
            return new oyi(i((mht) objH));
        } catch (Exception e) {
            return new lyi(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(htt httVar, yk6 yk6Var) {
        btt bttVar;
        List listA;
        if (yk6Var instanceof btt) {
            bttVar = (btt) yk6Var;
            int i = bttVar.j;
            if ((i & Level.ALL_INT) != 0) {
                bttVar.j = i - Level.ALL_INT;
            } else {
                bttVar = new btt(this, yk6Var);
            }
        } else {
            bttVar = new btt(this, yk6Var);
        }
        Object objB = bttVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bttVar.j;
        if (i2 == 0) {
            hzg.W(objB);
            zzs zzsVar = new zzs(httVar.h(), httVar.g(), 0, 0, httVar.a(), httVar.d(), httVar.f(), httVar.e(), httVar.b(), new Integer(httVar.c()), 12);
            bttVar.j = 1;
            objB = this.b.b(zzsVar, bttVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        pyi pyiVar = (pyi) objB;
        sst sstVar = (sst) pyiVar.b();
        if (sstVar != null && (listA = sstVar.a()) != null) {
            this.g.b(listA);
        }
        return pyiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        if (r6.d.f(r4, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(long r7, defpackage.yk6 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.dtt
            if (r0 == 0) goto L13
            r0 = r9
            dtt r0 = (defpackage.dtt) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            dtt r0 = new dtt
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L31
            if (r2 != r3) goto L2a
            defpackage.hzg.W(r9)
            goto L5c
        L2a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L31:
            long r7 = r0.h
            defpackage.hzg.W(r9)
            goto L47
        L37:
            defpackage.hzg.W(r9)
            r0.h = r7
            r0.k = r4
            b7j r9 = r6.e
            java.lang.Object r9 = r9.c(r7, r0)
            if (r9 != r1) goto L47
            goto L5b
        L47:
            het r9 = (defpackage.het) r9
            if (r9 == 0) goto L5c
            long r4 = r9.a()
            r0.h = r7
            r0.k = r3
            m7j r7 = r6.d
            java.lang.Object r7 = r7.f(r4, r0)
            if (r7 != r1) goto L5c
        L5b:
            return r1
        L5c:
            p2y r7 = defpackage.p2y.ReviewDeleted
            pyx r6 = r6.f
            r6.c(r7)
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gtt.f(long, yk6):java.lang.Object");
    }
}
