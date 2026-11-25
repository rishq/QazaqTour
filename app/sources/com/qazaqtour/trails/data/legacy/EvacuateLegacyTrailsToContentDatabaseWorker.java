package com.qazaqtour.trails.data.legacy;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.classic.Level;
import defpackage.e6i;
import defpackage.fu;
import defpackage.hzg;
import defpackage.io6;
import defpackage.k530;
import defpackage.ln1;
import defpackage.ofy;
import defpackage.vo6;
import defpackage.wua;
import defpackage.yk6;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/qazaqtour/trails/data/legacy/EvacuateLegacyTrailsToContentDatabaseWorker;", "Landroidx/work/CoroutineWorker;", "ez1", "trails-data"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class EvacuateLegacyTrailsToContentDatabaseWorker extends CoroutineWorker {
    public final e6i i;
    public final ofy j;
    public final io6 k;

    public EvacuateLegacyTrailsToContentDatabaseWorker(Context context, WorkerParameters workerParameters, e6i e6iVar, ofy ofyVar, io6 io6Var, DefaultConstructorMarker defaultConstructorMarker) {
        super(context, workerParameters);
        this.i = e6iVar;
        this.j = ofyVar;
        this.k = io6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object a(Continuation continuation) {
        wua wuaVar;
        if (continuation instanceof wua) {
            wuaVar = (wua) continuation;
            int i = wuaVar.j;
            if ((i & Level.ALL_INT) != 0) {
                wuaVar.j = i - Level.ALL_INT;
            } else {
                wuaVar = new wua(this, (yk6) continuation);
            }
        } else {
            wuaVar = new wua(this, (yk6) continuation);
        }
        Object objK0 = wuaVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wuaVar.j;
        if (i2 == 0) {
            hzg.W(objK0);
            fu fuVar = new fu(this, null);
            wuaVar.j = 1;
            objK0 = ln1.K0(this.k, fuVar, wuaVar);
            if (objK0 == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objK0);
        }
        objK0.getClass();
        return objK0;
    }
}
