package defpackage;

import java.io.File;
import java.io.FileFilter;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class jm6 implements FileFilter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jm6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                file.getClass();
                return byc.j(file).equals((String) obj);
            case 1:
                file.getClass();
                return byc.j(file).equals((String) obj);
            default:
                return file.isDirectory() && !Intrinsics.f(file.getName(), (String) ((ov9) obj).c);
        }
    }
}
