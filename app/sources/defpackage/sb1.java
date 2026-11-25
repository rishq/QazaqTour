package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.compose.foundation.lazy.layout.b;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.serialization.json.JsonDecodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sb1 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sb1(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String[] strArrNames;
        byte b = this.b;
        byte b2 = 0;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((ch4) obj2).mo44trySendJP2dKIU(obj);
                return Unit.a;
            case 1:
                ((vi5) obj2).E((Function0) obj);
                return Unit.a;
            case 2:
                return ((z13) obj2).v((Intent) obj);
            case 3:
                ((pd9) obj2).i((nml) obj, false);
                return Unit.a;
            case 4:
                return new ft9((gt9) obj2, (Function1) obj);
            case 5:
                ((byf) obj2).c.removeOnLayoutChangeListener((ixf) obj);
                return Unit.a;
            case 6:
                emv emvVar = (emv) obj2;
                u8h u8hVar = (u8h) obj;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                b9h b9hVar = u8hVar.a;
                jq6.M(u8hVar, emvVar);
                int iE = emvVar.e();
                for (int i = 0; i < iE; i++) {
                    List listG = emvVar.g(i);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : listG) {
                        if (obj3 instanceof x9h) {
                            arrayList.add(obj3);
                        }
                    }
                    x9h x9hVar = (x9h) CollectionsKt.z0(arrayList);
                    if (x9hVar != null && (strArrNames = x9hVar.names()) != null) {
                        for (String str : strArrNames) {
                            String str2 = Intrinsics.f(emvVar.b(), kmv.u) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                String str3 = "The suggested name '" + str + "' for " + str2 + ' ' + emvVar.f(i) + " is already one of the names for " + str2 + ' ' + emvVar.f(((Number) sjk.c(str, linkedHashMap)).intValue()) + " in " + emvVar;
                                throw new JsonDecodingException(ut3.p0(-1, str3, null, null, null), str3);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i));
                        }
                    }
                }
                if (!linkedHashMap.isEmpty()) {
                    return linkedHashMap;
                }
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                return aaaVar;
            case 7:
                h0p h0pVar = (h0p) obj;
                qzo qzoVar = (qzo) ((k49) obj2).getValue();
                return new rzo(h0pVar, qzoVar, new b((IntRange) ((ozh) h0pVar.d.f).getValue(), qzoVar));
            case 8:
                aaa aaaVar2 = aaa.b;
                aaaVar2.getClass();
                return new q1i((iju) obj2, aaaVar2, (eju) obj);
            case 9:
                nml nmlVar = (nml) obj;
                nmlVar.getClass();
                e6x e6xVar = ((sml) obj2).c;
                e6xVar.m(null, nuv.e(nmlVar, (Set) e6xVar.getValue()));
                return Unit.a;
            case 10:
                return ut3.V((String) obj2, aex.x, new emv[0], new egn(obj, (byte) 2));
            case 11:
                return al6.B0((Context) obj2, ((izq) obj).b);
            case 12:
                ((ozq) obj2).a.unregisterOnSharedPreferenceChangeListener((SharedPreferences.OnSharedPreferenceChangeListener) obj);
                return Unit.a;
            default:
                return ut3.V((String) obj2, vuq.u, new emv[0], new u1v((v1v) obj, b2));
        }
    }
}
