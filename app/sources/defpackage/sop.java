package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.Reader;
import java.net.MalformedURLException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sop extends yop {
    public final File e;

    public sop(File file, lp3 lp3Var) {
        this.e = file;
        j(lp3Var);
    }

    @Override // defpackage.yop
    public final ecw b() {
        String externalForm;
        String path = this.e.getPath();
        try {
            externalForm = new File(path).toURI().toURL().toExternalForm();
        } catch (MalformedURLException unused) {
            externalForm = null;
        }
        return new ecw(path, -1, -1, sbo.FILE, externalForm, null, null);
    }

    @Override // defpackage.yop
    public final et5 d() {
        return rr5.e(this.e.getName());
    }

    @Override // defpackage.yop
    public final Reader m() {
        boolean zF = qr5.f();
        File file = this.e;
        if (zF) {
            yop.q("Loading config from a file: " + file);
        }
        return yop.o(new FileInputStream(file));
    }

    @Override // defpackage.yop
    public final os5 p(String str) {
        File parentFile;
        File file;
        if (new File(str).isAbsolute()) {
            file = new File(str);
        } else {
            file = (new File(str).isAbsolute() || (parentFile = this.e.getParentFile()) == null) ? null : new File(parentFile, str);
        }
        if (file == null) {
            return null;
        }
        if (file.exists()) {
            yop.q(file + " exists, so loading it as a file");
            return new sop(file, this.b.u(null));
        }
        yop.q(file + " does not exist, so trying it as a classpath resource");
        return super.p(str);
    }

    @Override // defpackage.yop
    public final String toString() {
        return sop.class.getSimpleName() + "(" + this.e.getPath() + ")";
    }
}
