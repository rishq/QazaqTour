package defpackage;

import io.ktor.server.http.content.CompressedFileType;
import io.ktor.server.http.content.PreCompressedKt;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ow implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Set c;

    public /* synthetic */ ow(Set set, byte b) {
        this.b = b;
        this.c = set;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Set set = this.c;
        switch (b) {
            case 0:
                bih bihVar = (bih) obj;
                bihVar.getClass();
                bihVar.putStringSet("io.embrace.aeiHashCode", set);
                return Unit.a;
            case 1:
                bih bihVar2 = (bih) obj;
                bihVar2.getClass();
                bihVar2.putStringSet("io.embrace.userpersonas", set);
                return Unit.a;
            case 2:
                YearMonth yearMonth = (YearMonth) obj;
                yearMonth.getClass();
                return Boolean.valueOf(set.contains(yearMonth));
            case 3:
                prg prgVar = (prg) obj;
                prgVar.getClass();
                set.getClass();
                tfg tfgVar = prgVar.d;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                for (nqg mqgVar : tfgVar.b) {
                    if (mqgVar instanceof mqg) {
                        mqg mqgVar2 = (mqg) mqgVar;
                        tfg tfgVar2 = mqgVar2.a;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, tfgVar2));
                        for (yhz yhzVar : tfgVar2.b) {
                            arrayList2.add(yhz.a(yhzVar, null, set.contains(Long.valueOf(yhzVar.a)), null, false, 32639));
                        }
                        mqgVar = new mqg(isg.c0(arrayList2), mqgVar2.b);
                    }
                    arrayList.add(mqgVar);
                }
                return prg.a(prgVar, isg.c0(arrayList), null, null, null, false, false, null, null, null, 65527);
            default:
                return Boolean.valueOf(PreCompressedKt.bestCompressionFit$lambda$8(set, (CompressedFileType) obj));
        }
    }
}
