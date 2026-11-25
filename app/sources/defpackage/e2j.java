package defpackage;

import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e2j extends mgl implements z1j {
    public final char l;
    public final b2j m;
    public l8i n;
    public f2j o;

    /* JADX WARN: Multi-variable type inference failed */
    public e2j(int i, b2j b2jVar) {
        this.l = i;
        this.m = b2jVar;
        b2jVar.registerListener(i, this);
    }

    @Override // defpackage.xqi
    public final void g() {
        this.m.startLoading();
    }

    @Override // defpackage.xqi
    public final void h() {
        this.m.stopLoading();
    }

    @Override // defpackage.xqi
    public final void j(nzn nznVar) {
        super.j(nznVar);
        this.n = null;
        this.o = null;
    }

    public final void l() {
        b2j b2jVar = this.m;
        b2jVar.cancelLoad();
        b2jVar.abandon();
        f2j f2jVar = this.o;
        if (f2jVar != null) {
            j(f2jVar);
            if (f2jVar.d) {
                f2jVar.c.onLoaderReset(f2jVar.b);
            }
        }
        b2jVar.unregisterListener(this);
        if (f2jVar != null) {
            boolean z = f2jVar.d;
        }
        b2jVar.reset();
    }

    public final void m(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.l);
        printWriter.print(" mArgs=");
        printWriter.println((Object) null);
        printWriter.print(str);
        printWriter.print("mLoader=");
        b2j b2jVar = this.m;
        printWriter.println(b2jVar);
        b2jVar.dump(str.concat("  "), fileDescriptor, printWriter, strArr);
        if (this.o != null) {
            printWriter.print(str);
            printWriter.print("mCallbacks=");
            printWriter.println(this.o);
            f2j f2jVar = this.o;
            String strConcat = str.concat("  ");
            f2jVar.getClass();
            printWriter.print(strConcat);
            printWriter.print("mDeliveredData=");
            printWriter.println(f2jVar.d);
        }
        printWriter.print(str);
        printWriter.print("mData=");
        printWriter.println(b2jVar.dataToString(d()));
        printWriter.print(str);
        printWriter.print("mStarted=");
        printWriter.println(this.c > 0);
    }

    public final void n() {
        l8i l8iVar = this.n;
        f2j f2jVar = this.o;
        if (l8iVar == null || f2jVar == null) {
            return;
        }
        super.j(f2jVar);
        e(l8iVar, f2jVar);
    }

    public final b2j o(l8i l8iVar, c2j c2jVar) {
        b2j b2jVar = this.m;
        f2j f2jVar = new f2j(b2jVar, c2jVar);
        e(l8iVar, f2jVar);
        nzn nznVar = this.o;
        if (nznVar != null) {
            j(nznVar);
        }
        this.n = l8iVar;
        this.o = f2jVar;
        return b2jVar;
    }

    public final String toString() {
        StringBuilder sbR = u.r(64, "LoaderInfo{");
        sbR.append(Integer.toHexString(System.identityHashCode(this)));
        sbR.append(" #");
        sbR.append((int) this.l);
        sbR.append(" : ");
        Class<?> cls = this.m.getClass();
        sbR.append(cls.getSimpleName());
        sbR.append("{");
        sbR.append(Integer.toHexString(System.identityHashCode(cls)));
        sbR.append("}}");
        return sbR.toString();
    }
}
