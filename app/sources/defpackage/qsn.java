package defpackage;

import com.alltrails.infra.deeplink.navtypes.ResultEntryPoint;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qsn {
    public final long a;
    public final long b;
    public final File c;
    public final ResultEntryPoint d;
    public final String e;
    public final String f;

    public qsn(long j, long j2, File file, ResultEntryPoint resultEntryPoint, String str, String str2) {
        file.getClass();
        resultEntryPoint.getClass();
        this.a = j;
        this.b = j2;
        this.c = file;
        this.d = resultEntryPoint;
        this.e = str;
        this.f = str2;
    }

    public static qsn a(qsn qsnVar, long j, String str, int i) {
        long j2 = qsnVar.a;
        if ((i & 2) != 0) {
            j = qsnVar.b;
        }
        long j3 = j;
        File file = qsnVar.c;
        ResultEntryPoint resultEntryPoint = qsnVar.d;
        String str2 = qsnVar.e;
        if ((i & 32) != 0) {
            str = qsnVar.f;
        }
        qsnVar.getClass();
        file.getClass();
        resultEntryPoint.getClass();
        return new qsn(j2, j3, file, resultEntryPoint, str2, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qsn)) {
            return false;
        }
        qsn qsnVar = (qsn) obj;
        return this.a == qsnVar.a && this.b == qsnVar.b && Intrinsics.f(this.c, qsnVar.c) && this.d == qsnVar.d && Intrinsics.f(this.e, qsnVar.e) && Intrinsics.f(this.f, qsnVar.f);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b)) * 31)) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "ObservationResultData(observationLocalId=", ", selectedSuggestionId=");
        sbP.append(this.b);
        sbP.append(", imageFile=");
        sbP.append(this.c);
        sbP.append(", entryPoint=");
        sbP.append(this.d);
        sbP.append(", uri=");
        sbP.append(this.e);
        return u.q(sbP, ", imageReferenceClicked=", this.f, ")");
    }
}
