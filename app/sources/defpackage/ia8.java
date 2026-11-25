package defpackage;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ia8 {
    public final Context a;
    public final String b;
    public final ksx c;
    public final pnj d;
    public final List e;
    public final boolean f;
    public final avt g;
    public final Executor h;
    public final Executor i;
    public final Intent j;
    public final boolean k;
    public final boolean l;
    public final Set m;
    public final String n;
    public final File o;
    public final Callable p;
    public final List q;
    public final List r;
    public final boolean s;
    public final pfu t;
    public final CoroutineContext u;

    public ia8(Context context, String str, ksx ksxVar, pnj pnjVar, List list, boolean z, avt avtVar, Executor executor, Executor executor2, Intent intent, boolean z2, boolean z3, Set set, String str2, File file, Callable callable, List list2, List list3, boolean z4, pfu pfuVar, CoroutineContext coroutineContext) {
        context.getClass();
        avtVar.getClass();
        executor.getClass();
        executor2.getClass();
        this.a = context;
        this.b = str;
        this.c = ksxVar;
        this.d = pnjVar;
        this.e = list;
        this.f = z;
        this.g = avtVar;
        this.h = executor;
        this.i = executor2;
        this.j = intent;
        this.k = z2;
        this.l = z3;
        this.m = set;
        this.n = str2;
        this.o = file;
        this.p = callable;
        this.q = list2;
        this.r = list3;
        this.s = z4;
        this.t = pfuVar;
        this.u = coroutineContext;
    }
}
