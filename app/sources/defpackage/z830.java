package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z830 extends v4e implements d4e {
    public static final z830 b = new z830(6, a930.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);

    @Override // defpackage.d4e
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        Context context = (Context) obj;
        kt5 kt5Var = (kt5) obj2;
        iey ieyVar = (iey) obj3;
        WorkDatabase workDatabase = (WorkDatabase) obj4;
        bfz bfzVar = (bfz) obj5;
        wbr wbrVar = (wbr) obj6;
        context.getClass();
        kt5Var.getClass();
        ieyVar.getClass();
        workDatabase.getClass();
        bfzVar.getClass();
        String str = bwu.a;
        w3y w3yVar = new w3y(context, workDatabase, kt5Var);
        rro.a(context, SystemJobService.class, true);
        tgj.d().a(bwu.a, "Created SystemJobScheduler and enabled SystemJobService");
        return iz4.j(w3yVar, new y4f(context, kt5Var, bfzVar, wbrVar, new s39(wbrVar, ieyVar), ieyVar));
    }
}
