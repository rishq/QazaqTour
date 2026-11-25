package defpackage;

import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface zwi {
    public static final /* synthetic */ s2l d = s2l.l;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static Object e(wwi wwiVar, lvw lvwVar, ji1 ji1Var, yk6 yk6Var) throws Throwable {
        xwi xwiVar;
        String str;
        lvw lvwVar2;
        Throwable th;
        lvw lvwVar3;
        if (yk6Var instanceof xwi) {
            xwiVar = (xwi) yk6Var;
            int i = xwiVar.m;
            if ((i & Level.ALL_INT) != 0) {
                xwiVar.m = i - Level.ALL_INT;
            } else {
                xwiVar = new xwi(wwiVar, yk6Var);
            }
        } else {
            xwiVar = new xwi(wwiVar, yk6Var);
        }
        Object obj = xwiVar.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = xwiVar.m;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvw lvwVar4 = xwiVar.j;
            String str2 = xwiVar.i;
            lvw lvwVar5 = xwiVar.h;
            try {
                hzg.W(obj);
                str = str2;
                lvwVar3 = lvwVar4;
                lvwVar = lvwVar5;
                phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar3.c);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                str = str2;
                lvwVar2 = lvwVar4;
                lvwVar = lvwVar5;
                phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
                throw th;
            }
        }
        hzg.W(obj);
        ofy ofyVar = lvwVar.a;
        eaz eazVar = lvwVar.b;
        str = "loadLiveShareMapIntoRecorder";
        ruw ruwVar = new ruw("loadLiveShareMapIntoRecorder", lvwVar.c);
        lvw lvwVar6 = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("loadLiveShareMapIntoRecorder", lvwVar.a.o(), eazVar, ruwVar);
        try {
            xwiVar.h = lvwVar;
            xwiVar.i = "loadLiveShareMapIntoRecorder";
            xwiVar.j = lvwVar6;
            xwiVar.m = 1;
            Object objInvoke = ji1Var.invoke(lvwVar6, xwiVar);
            if (objInvoke == obj2) {
                return obj2;
            }
            lvwVar3 = lvwVar6;
            obj = objInvoke;
            phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar3.c);
            return obj;
        } catch (Throwable th3) {
            lvwVar2 = lvwVar6;
            th = th3;
            phd.l(str, str, lvwVar.a.o(), lvwVar.b, lvwVar2.c);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static Object t(zwi zwiVar, laz lazVar, ibd ibdVar, yk6 yk6Var) throws Throwable {
        ywi ywiVar;
        String str;
        lvw lvwVar;
        Throwable th;
        lvw lvwVar2;
        if (yk6Var instanceof ywi) {
            ywiVar = (ywi) yk6Var;
            int i = ywiVar.m;
            if ((i & Level.ALL_INT) != 0) {
                ywiVar.m = i - Level.ALL_INT;
            } else {
                ywiVar = new ywi(zwiVar, yk6Var);
            }
        } else {
            ywiVar = new ywi(zwiVar, yk6Var);
        }
        Object obj = ywiVar.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = ywiVar.m;
        if (i2 != 0) {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvw lvwVar3 = ywiVar.j;
            String str2 = ywiVar.i;
            laz lazVar2 = ywiVar.h;
            try {
                hzg.W(obj);
                str = str2;
                lvwVar2 = lvwVar3;
                lazVar = lazVar2;
                phd.l(str, str, lazVar.a.o(), lazVar.b, lvwVar2.c);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                str = str2;
                lvwVar = lvwVar3;
                lazVar = lazVar2;
                phd.l(str, str, lazVar.a.o(), lazVar.b, lvwVar.c);
                throw th;
            }
        }
        hzg.W(obj);
        ofy ofyVar = lazVar.a;
        eaz eazVar = lazVar.b;
        str = "syncLiveShare";
        ruw ruwVar = new ruw("syncLiveShare", lazVar.c);
        lvw lvwVar4 = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("syncLiveShare", lazVar.a.o(), eazVar, ruwVar);
        try {
            ywiVar.h = lazVar;
            ywiVar.i = "syncLiveShare";
            ywiVar.j = lvwVar4;
            ywiVar.m = 1;
            Object objInvoke = ibdVar.invoke(lvwVar4, ywiVar);
            if (objInvoke == obj2) {
                return obj2;
            }
            lvwVar2 = lvwVar4;
            obj = objInvoke;
            phd.l(str, str, lazVar.a.o(), lazVar.b, lvwVar2.c);
            return obj;
        } catch (Throwable th3) {
            lvwVar = lvwVar4;
            th = th3;
            phd.l(str, str, lazVar.a.o(), lazVar.b, lvwVar.c);
            throw th;
        }
    }
}
