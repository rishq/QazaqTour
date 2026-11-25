package com.google.android.gms.tasks;

import android.os.Looper;
import defpackage.bif;
import defpackage.bt30;
import defpackage.cn1;
import defpackage.hpk;
import defpackage.jey;
import defpackage.k530;
import defpackage.og9;
import defpackage.p410;
import defpackage.w470;
import defpackage.z250;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class Tasks {
    public static Object a(Task task, long j, TimeUnit timeUnit) throws TimeoutException {
        cn1.w("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            k530.f("Must not be called on GoogleApiHandler thread.");
            return null;
        }
        cn1.y(task, "Task must not be null");
        cn1.y(timeUnit, "TimeUnit must not be null");
        if (task.isComplete()) {
            return g(task);
        }
        hpk hpkVar = new hpk((byte) 25);
        Executor executor = jey.b;
        task.addOnSuccessListener(executor, hpkVar);
        task.addOnFailureListener(executor, hpkVar);
        task.addOnCanceledListener(executor, hpkVar);
        if (hpkVar.P(j, timeUnit)) {
            return g(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static <TResult> TResult await(Task<TResult> task) throws ExecutionException, InterruptedException {
        cn1.w("Must not be called on the main application thread");
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            k530.f("Must not be called on GoogleApiHandler thread.");
            return null;
        }
        cn1.y(task, "Task must not be null");
        if (task.isComplete()) {
            return (TResult) g(task);
        }
        hpk hpkVar = new hpk((byte) 25);
        og9 og9Var = jey.b;
        task.addOnSuccessListener(og9Var, hpkVar);
        task.addOnFailureListener(og9Var, hpkVar);
        task.addOnCanceledListener(og9Var, hpkVar);
        hpkVar.O();
        return (TResult) g(task);
    }

    public static w470 b(Executor executor, Callable callable) {
        cn1.y(executor, "Executor must not be null");
        w470 w470Var = new w470();
        executor.execute(new z250(w470Var, callable, (byte) 20));
        return w470Var;
    }

    public static w470 c(Exception exc) {
        w470 w470Var = new w470();
        w470Var.c(exc);
        return w470Var;
    }

    public static w470 d(Object obj) {
        w470 w470Var = new w470();
        w470Var.a(obj);
        return w470Var;
    }

    public static w470 e(List list) {
        if (list == null || list.isEmpty()) {
            return d(null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Task) it.next()) == null) {
                k530.j("null tasks are not accepted");
                return null;
            }
        }
        w470 w470Var = new w470();
        bt30 bt30Var = new bt30(list.size(), w470Var);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Task task = (Task) it2.next();
            og9 og9Var = jey.b;
            task.addOnSuccessListener(og9Var, bt30Var);
            task.addOnFailureListener(og9Var, bt30Var);
            task.addOnCanceledListener(og9Var, bt30Var);
        }
        return w470Var;
    }

    public static Task f(Task... taskArr) {
        if (taskArr.length == 0) {
            return d(Collections.EMPTY_LIST);
        }
        List listAsList = Arrays.asList(taskArr);
        bif bifVar = jey.a;
        if (listAsList == null || listAsList.isEmpty()) {
            return d(Collections.EMPTY_LIST);
        }
        List list = listAsList;
        return e(list).continueWithTask(bifVar, new p410(list));
    }

    public static Object g(Task task) throws ExecutionException {
        if (task.isSuccessful()) {
            return task.getResult();
        }
        if (task.isCanceled()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task.getException());
    }
}
