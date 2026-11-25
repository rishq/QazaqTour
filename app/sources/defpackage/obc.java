package defpackage;

import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class obc extends zud {
    public final /* synthetic */ byte c;
    public boolean d;
    public final Function1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ obc(ygw ygwVar, Function1 function1, byte b) {
        super(ygwVar);
        this.c = b;
        this.e = function1;
    }

    @Override // defpackage.zud, defpackage.ygw
    public final void S(fm3 fm3Var, long j) throws EOFException {
        byte b = this.c;
        Function1 function1 = this.e;
        switch (b) {
            case 0:
                fm3Var.getClass();
                if (this.d) {
                    fm3Var.skip(j);
                } else {
                    try {
                        this.b.S(fm3Var, j);
                    } catch (IOException e) {
                        this.d = true;
                        function1.invoke(e);
                        return;
                    }
                }
                break;
            default:
                if (this.d) {
                    fm3Var.skip(j);
                } else {
                    try {
                        super.S(fm3Var, j);
                    } catch (IOException e2) {
                        this.d = true;
                        ((vz) function1).invoke(e2);
                    }
                }
                break;
        }
    }

    @Override // defpackage.zud, defpackage.ygw, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        byte b = this.c;
        Function1 function1 = this.e;
        switch (b) {
            case 0:
                if (!this.d) {
                    try {
                        super.close();
                    } catch (IOException e) {
                        this.d = true;
                        function1.invoke(e);
                    }
                    break;
                }
                break;
            default:
                try {
                    super.close();
                } catch (IOException e2) {
                    this.d = true;
                    ((vz) function1).invoke(e2);
                    return;
                }
                break;
        }
    }

    @Override // defpackage.zud, defpackage.ygw, java.io.Flushable
    public final void flush() {
        byte b = this.c;
        Function1 function1 = this.e;
        switch (b) {
            case 0:
                if (!this.d) {
                    try {
                        super.flush();
                    } catch (IOException e) {
                        this.d = true;
                        function1.invoke(e);
                    }
                    break;
                }
                break;
            default:
                try {
                    super.flush();
                } catch (IOException e2) {
                    this.d = true;
                    ((vz) function1).invoke(e2);
                    return;
                }
                break;
        }
    }
}
