package defpackage;

import com.qazaqtour.qazaqtour.R;
import java.util.UUID;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x8n implements pyo {
    public static final long a = UUID.randomUUID().getLeastSignificantBits();

    @Override // defpackage.pyo
    public final Object a(Object obj, Object obj2) {
        qig qigVar = (qig) obj;
        qig qigVar2 = (qig) obj2;
        t7n t7nVar = qigVar != null ? qigVar.b : null;
        t7n t7nVar2 = qigVar2 != null ? qigVar2.b : null;
        if (t7nVar == null) {
            return new jcn(a, R.dimen.space_8);
        }
        if (!(t7nVar instanceof r7n) || !(t7nVar2 instanceof s7n)) {
            return null;
        }
        String strE = ((r7n) t7nVar).e();
        strE.getClass();
        byte[] bytes = strE.concat("-spacer").getBytes(Charsets.UTF_8);
        bytes.getClass();
        return new jcn(UUID.nameUUIDFromBytes(bytes).getLeastSignificantBits(), R.dimen.space_24);
    }
}
