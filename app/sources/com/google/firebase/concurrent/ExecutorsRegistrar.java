package com.google.firebase.concurrent;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.eo1;
import defpackage.fa10;
import defpackage.ftr;
import defpackage.gy2;
import defpackage.j9i;
import defpackage.lr6;
import defpackage.xf5;
import defpackage.yf5;
import defpackage.yvh;
import defpackage.ze3;
import defpackage.zg5;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final yvh a = new yvh(new zg5(1));
    public static final yvh b = new yvh(new zg5(2));
    public static final yvh c = new yvh(new zg5(3));
    public static final yvh d = new yvh(new zg5(4));

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        ftr ftrVar = new ftr(gy2.class, ScheduledExecutorService.class);
        ftr[] ftrVarArr = {new ftr(gy2.class, ExecutorService.class), new ftr(gy2.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(ftrVar);
        for (int i = 0; i < 2; i++) {
            eo1.n(ftrVarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, ftrVarArr);
        yf5 yf5Var = new yf5(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new lr6((byte) 19), hashSet3);
        ftr ftrVar2 = new ftr(ze3.class, ScheduledExecutorService.class);
        ftr[] ftrVarArr2 = {new ftr(ze3.class, ExecutorService.class), new ftr(ze3.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(ftrVar2);
        for (int i2 = 0; i2 < 2; i2++) {
            eo1.n(ftrVarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, ftrVarArr2);
        yf5 yf5Var2 = new yf5(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new lr6((byte) 20), hashSet6);
        ftr ftrVar3 = new ftr(j9i.class, ScheduledExecutorService.class);
        ftr[] ftrVarArr3 = {new ftr(j9i.class, ExecutorService.class), new ftr(j9i.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(ftrVar3);
        for (int i3 = 0; i3 < 2; i3++) {
            eo1.n(ftrVarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, ftrVarArr3);
        yf5 yf5Var3 = new yf5(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new lr6((byte) 21), hashSet9);
        xf5 xf5VarA = yf5.a(new ftr(fa10.class, Executor.class));
        xf5VarA.f = new lr6((byte) 22);
        return Arrays.asList(yf5Var, yf5Var2, yf5Var3, xf5VarA.b());
    }
}
