package defpackage;

import java.io.Closeable;
import kotlin.Unit;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uh9 implements Closeable {
    public final sh9 b;
    public boolean c;
    public final /* synthetic */ zh9 d;

    public uh9(zh9 zh9Var, sh9 sh9Var) {
        this.d = zh9Var;
        this.b = sh9Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.c) {
            return;
        }
        this.c = true;
        zh9 zh9Var = this.d;
        synchronized (zh9Var) {
            try {
                sh9 sh9Var = this.b;
                int i = sh9Var.h - 1;
                sh9Var.h = i;
                if (i == 0 && sh9Var.f) {
                    Regex regex = zh9.r;
                    zh9Var.m(sh9Var);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
