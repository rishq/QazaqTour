package defpackage;

import android.R;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import io.ktor.http.LinkHeader;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class wj30 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ gk30 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wj30(gk30 gk30Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = gk30Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        gk30 gk30Var = this.i;
        switch (b) {
            case 0:
                return new wj30(gk30Var, continuation, (byte) 0);
            default:
                return new wj30(gk30Var, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                break;
        }
        return ((wj30) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:157:0x0252  */
    /* JADX WARN: Code duplicated, block: B:173:0x028f  */
    /* JADX WARN: Code duplicated, block: B:218:0x0217 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10, types: [y9a] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.util.ArrayList] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws JSONException {
        int i;
        Long lP0;
        Object arrayList;
        String str;
        CharSequence title;
        String string;
        View viewFindViewById;
        String string2;
        ActionBar actionBar;
        JSONObject jSONObject;
        Collection collection;
        Window window;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                gk30 gk30Var = this.i;
                File fileP = gk30Var.p();
                if (fileP != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - gk30Var.b;
                    File[] fileArrListFiles = fileP.listFiles(new kc9((byte) 1));
                    if (fileArrListFiles != null) {
                        i = 0;
                        for (File file : fileArrListFiles) {
                            file.getClass();
                            String str2 = (String) CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default(byc.j(file), new String[]{"_"}, false, 0, 6, null));
                            if (((str2 == null || (lP0 = StringsKt.p0(10, str2)) == null) ? 0L : lP0.longValue()) < jCurrentTimeMillis) {
                                file.delete();
                                i++;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    if (i > 0) {
                        si30 si30Var = si30.a;
                        si30.c(d6e.h(i, "[WireframeRecorder] Trimmed ", " old frame(s) outside replay window"), ezw.DEBUG, 0, 4);
                    }
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                long jNanoTime = System.nanoTime();
                pi30 pi30Var = pi30.b;
                View viewN = pi30.n();
                if (viewN != null) {
                    Object objN = li30.n(viewN, this.i.d);
                    ect ectVar = gct.c;
                    if (objN instanceof fct) {
                        objN = null;
                    }
                    JSONObject jSONObject2 = (JSONObject) objN;
                    if (jSONObject2 != null) {
                        gk30 gk30Var2 = this.i;
                        LinkedHashMap linkedHashMap = gk30Var2.l;
                        Activity activityM = pi30.m();
                        if (activityM != null) {
                            Activity activityM2 = pi30.m();
                            q qVar = activityM2 instanceof q ? (q) activityM2 : null;
                            if (qVar == null || qVar.isDestroyed() || qVar.isFinishing()) {
                                collection = y9a.b;
                            } else {
                                try {
                                    y supportFragmentManager = qVar.getSupportFragmentManager();
                                    supportFragmentManager.getClass();
                                    if (supportFragmentManager.K || supportFragmentManager.T()) {
                                        collection = y9a.b;
                                    } else {
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Fragment fragment : supportFragmentManager.c.f()) {
                                            try {
                                                if (fragment.isAdded() && !fragment.isDetached() && !fragment.isRemoving()) {
                                                    Dialog dialog = fragment instanceof BottomSheetDialogFragment ? ((BottomSheetDialogFragment) fragment).m : fragment instanceof DialogFragment ? ((DialogFragment) fragment).m : null;
                                                    if (dialog != null && dialog.isShowing() && (window = dialog.getWindow()) != null) {
                                                        arrayList2.add(window);
                                                    }
                                                }
                                            } catch (Exception unused) {
                                            }
                                        }
                                        collection = arrayList2;
                                    }
                                } catch (Exception unused2) {
                                    collection = y9a.b;
                                }
                            }
                            ArrayList arrayListO0 = CollectionsKt.O0(collection);
                            for (Window window2 : pi30.j()) {
                                if (!arrayListO0.isEmpty()) {
                                    Iterator it = arrayListO0.iterator();
                                    do {
                                        if (it.hasNext()) {
                                        }
                                    } while (((Window) it.next()) != window2);
                                }
                                arrayListO0.add(window2);
                            }
                            Set<Window> setQ0 = CollectionsKt.Q0(arrayListO0);
                            Iterator it2 = nuv.f(linkedHashMap.keySet(), setQ0).iterator();
                            while (it2.hasNext()) {
                                vg30 vg30Var = (vg30) linkedHashMap.remove((Window) it2.next());
                                if (vg30Var != null) {
                                    vg30Var.b();
                                }
                            }
                            for (Window window3 : setQ0) {
                                if (!linkedHashMap.containsKey(window3)) {
                                    vg30 vg30Var2 = new vg30(activityM, window3, new zj30(gk30Var2, (byte) 2), new ak30(gk30Var2, (byte) 2));
                                    vg30Var2.a();
                                    linkedHashMap.put(window3, vg30Var2);
                                }
                            }
                        }
                        ArrayList arrayListO = pi30.o();
                        if (arrayListO.isEmpty()) {
                            arrayList = y9a.b;
                        } else {
                            gk30 gk30Var3 = this.i;
                            arrayList = new ArrayList();
                            Iterator it3 = arrayListO.iterator();
                            while (it3.hasNext()) {
                                Object objN2 = li30.n((View) it3.next(), gk30Var3.d);
                                if (objN2 instanceof fct) {
                                    objN2 = null;
                                }
                                JSONObject jSONObject3 = (JSONObject) objN2;
                                if (jSONObject3 != null) {
                                    jSONObject3.put("isModal", true);
                                } else {
                                    jSONObject3 = null;
                                }
                                if (jSONObject3 != null) {
                                    arrayList.add(jSONObject3);
                                }
                            }
                        }
                        if (this.i.x) {
                            pi30 pi30Var2 = pi30.b;
                            Activity activityM3 = pi30.m();
                            this.i.v = li30.i(activityM3);
                            gk30 gk30Var4 = this.i;
                            if (activityM3 == null) {
                                jSONObject = null;
                            } else {
                                try {
                                    viewFindViewById = activityM3.findViewById(R.id.content);
                                } catch (Exception unused3) {
                                    viewFindViewById = null;
                                }
                                if (!(viewFindViewById instanceof ViewGroup) || li30.o((ViewGroup) viewFindViewById) == null) {
                                    try {
                                        mk1 mk1Var = activityM3 instanceof mk1 ? (mk1) activityM3 : null;
                                        xb supportActionBar = mk1Var != null ? mk1Var.getSupportActionBar() : null;
                                        if (supportActionBar == null || !supportActionBar.i()) {
                                            try {
                                                actionBar = activityM3.getActionBar();
                                                if (actionBar == null && actionBar.isShowing()) {
                                                    CharSequence title2 = actionBar.getTitle();
                                                    if (title2 == null || (string2 = title2.toString()) == null || StringsKt.T(string2)) {
                                                        string2 = null;
                                                    }
                                                    if (string2 == null) {
                                                        string2 = null;
                                                    }
                                                } else {
                                                    string2 = null;
                                                }
                                            } catch (Exception e) {
                                                si30 si30Var2 = si30.a;
                                                si30.c("WIREFRAME CAPTURE ERROR: " + e + ".stackTrace", ezw.ERROR, 0, 4);
                                            }
                                        } else {
                                            CharSequence charSequenceF = supportActionBar.f();
                                            if (charSequenceF == null || (string2 = charSequenceF.toString()) == null || StringsKt.T(string2)) {
                                                string2 = null;
                                            }
                                            if (string2 == null) {
                                                actionBar = activityM3.getActionBar();
                                                if (actionBar == null) {
                                                    string2 = null;
                                                } else {
                                                    string2 = null;
                                                }
                                            }
                                        }
                                    } catch (Exception e2) {
                                        si30 si30Var3 = si30.a;
                                        si30.c("WIREFRAME CAPTURE ERROR: " + e2 + ".stackTrace", ezw.ERROR, 0, 4);
                                    }
                                    if (string2 == null) {
                                        jSONObject = null;
                                    } else {
                                        jSONObject = new JSONObject();
                                        jSONObject.put(LinkHeader.Parameters.Title, string2);
                                    }
                                } else {
                                    jSONObject = null;
                                }
                            }
                            gk30Var4.w = jSONObject;
                            this.i.x = false;
                            break;
                        }
                        gk30 gk30Var5 = this.i;
                        long jNanoTime2 = System.nanoTime() - jNanoTime;
                        gk30Var5.getClass();
                        pi30 pi30Var3 = pi30.b;
                        Activity activityM4 = pi30.m();
                        JSONObject jSONObject4 = gk30Var5.w;
                        if (jSONObject4 != null && (string = jSONObject4.optString(LinkHeader.Parameters.Title)) != null) {
                            if (string.length() <= 0) {
                                string = null;
                            }
                            if (string == null) {
                                if (activityM4 != null) {
                                }
                                str = "";
                            } else {
                                str = string;
                            }
                        } else if (activityM4 != null || (title = activityM4.getTitle()) == null) {
                            str = "";
                        } else {
                            string = title.toString();
                            str = string;
                        }
                        cl30 cl30Var = gk30Var5.C;
                        int i2 = gk30.i(jSONObject2.optJSONObject("rootView"));
                        String simpleName = activityM4 != null ? activityM4.getClass().getSimpleName() : null;
                        cl30Var.c(jNanoTime2, simpleName == null ? "" : simpleName, str, i2);
                        return new Pair(jSONObject2, arrayList);
                    }
                }
                return null;
        }
    }
}
