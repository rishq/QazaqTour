package defpackage;

import java.io.File;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tp6 implements Comparator {
    public final /* synthetic */ byte b;

    public /* synthetic */ tp6(byte b) {
        this.b = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
            case 1:
                return ((File) obj2).getName().compareTo(((File) obj).getName());
            case 2:
                String name = ((File) obj).getName();
                byte b = hr6.f;
                return name.substring(0, b).compareTo(((File) obj2).getName().substring(0, b));
            case 3:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b2 = bArr[i];
                    byte b3 = bArr2[i];
                    if (b2 != b3) {
                        return b2 - b3;
                    }
                }
                return 0;
            case 4:
                bvh bvhVar = (bvh) obj;
                bvh bvhVar2 = (bvh) obj2;
                return bvhVar.H.p.N0() == bvhVar2.H.p.N0() ? Intrinsics.g(bvhVar.x(), bvhVar2.x()) : Float.compare(bvhVar.H.p.N0(), bvhVar2.H.p.N0());
            default:
                return ((mr2) ((gq6) obj)).a.compareTo(((mr2) ((gq6) obj2)).a);
        }
    }
}
