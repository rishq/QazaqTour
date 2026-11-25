package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.mapbox.maps.Style;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rv6 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rv6(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                return new rv6((x930) obj2, continuation, (byte) 0);
            case 1:
                return new rv6((ct10) obj2, continuation, (byte) 1);
            case 2:
                return new rv6((s39) obj2, continuation, (byte) 2);
            case 3:
                return new rv6((zse) obj2, continuation, (byte) 3);
            case 4:
                return new rv6((MapDisplayFragment) obj2, continuation, (byte) 4);
            case 5:
                return new rv6((g7) obj2, continuation, (byte) 5);
            case 6:
                return new rv6((e1r) obj2, continuation, (byte) 6);
            case 7:
                return new rv6((a4r) obj2, continuation, (byte) 7);
            default:
                return new rv6((ag10) obj2, continuation, (byte) 8);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((rv6) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((rv6) create((ct10) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((rv6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((rv6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((rv6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((rv6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((rv6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((rv6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((rv6) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        String strU;
        File[] fileArrListFiles;
        File filesDir = null;
        int i = 0;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((a4y) ((x930) this.i).c).c();
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return (ct10) this.i;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Context context = (Context) ((s39) this.i).c;
                synchronized (isg.class) {
                    try {
                        strU = isg.a;
                        if (strU == null) {
                            while (filesDir == null && i < 3) {
                                filesDir = context.getFilesDir();
                                i++;
                            }
                            File file = new File(filesDir, "INSTALLATION");
                            try {
                                if (!file.exists()) {
                                    isg.b = true;
                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                    fileOutputStream.write(UUID.randomUUID().toString().getBytes());
                                    fileOutputStream.close();
                                }
                                strU = isg.U(file);
                                isg.a = strU;
                            } catch (Exception e) {
                                throw new RuntimeException(e);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return strU;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                g43 g43Var = i43.Companion;
                String layerUid = ((zse) this.i).a.a().getLayerUid();
                g43Var.getClass();
                i43 i43VarA = g43.a(layerUid);
                return i43VarA == null ? g43.b() : i43VarA;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                MapDisplayFragment mapDisplayFragment = (MapDisplayFragment) this.i;
                Style mapStyle = mapDisplayFragment.getMapStyle();
                if (mapStyle != null) {
                    Iterator it = mapDisplayFragment.getViewModel().C.iterator();
                    while (it.hasNext()) {
                        ((wtj) it.next()).a(mapStyle);
                    }
                }
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                g7 g7Var = (g7) this.i;
                g0r g0rVar = (g0r) g7Var.b;
                if (!g0rVar.a.getBoolean("HAS_MIGRATED_METRIC_SETTING", false)) {
                    Resources resources = g0rVar.b;
                    String string = resources.getString(R.string.preference_key_unit_system);
                    string.getClass();
                    String string2 = g0rVar.a.getString(string, null);
                    Boolean boolValueOf = mbj.h0(string2) ? Boolean.valueOf(Intrinsics.f(resources.getString(R.string.preference_units_metric), string2)) : null;
                    if (boolValueOf != null && ((hm2) ((wvh) g7Var.c).get()).k.t()) {
                        ((ba20) ((wvh) g7Var.d).get()).h0(boolValueOf.booleanValue());
                    }
                    g0rVar.h("HAS_MIGRATED_METRIC_SETTING", true);
                }
                return Unit.a;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                File fileE = ((e1r) this.i).b.e();
                if (fileE.exists() && (fileArrListFiles = fileE.listFiles()) != null) {
                    int length = fileArrListFiles.length;
                    while (i < length) {
                        fileArrListFiles[i].delete();
                        i++;
                    }
                }
                return fileE;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((a4r) this.i).a();
                return Unit.a;
            default:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((ag10) this.i).j.e();
                return Unit.a;
        }
    }
}
