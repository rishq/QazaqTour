package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import io.ktor.http.ContentType;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ym40 {
    public static /* synthetic */ boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static WindowManager.LayoutParams b() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 0, 0, -2);
        layoutParams.flags = ((Integer) qb40.d.c.a(xa40.I7)).intValue();
        layoutParams.type = 2;
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    public static AbstractList c(List list, iz50 iz50Var) {
        return list != null ? new bqi(list, iz50Var) : new cqi(list, iz50Var);
    }

    public static JSONObject d(String str, Context context, Point point, Point point2) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    int i = point2.x;
                    ua40 ua40Var = ua40.f;
                    jSONObject3.put("x", ua40Var.a.f(i, context));
                    jSONObject3.put("y", ua40Var.a.f(point2.y, context));
                    jSONObject3.put("start_x", ua40Var.a.f(point.x, context));
                    jSONObject3.put("start_y", ua40Var.a.f(point.y, context));
                    jSONObject = jSONObject3;
                } catch (JSONException e) {
                    zvz.U("Error occurred while putting signals into JSON object.", e);
                }
                jSONObject2.put("click_point", jSONObject);
                jSONObject2.put("asset_id", str);
                return jSONObject2;
            } catch (Exception e2) {
                e = e2;
                jSONObject = jSONObject2;
                zvz.U("Error occurred while grabbing click signals.", e);
                return jSONObject;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public static JSONObject e(Context context, Map map, Map map2, View view, ImageView.ScaleType scaleType) {
        int[] iArr;
        JSONObject jSONObject;
        JSONObject jSONObject2 = new JSONObject();
        if (map != null && view != null) {
            int i = 2;
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                View view2 = (View) ((WeakReference) entry.getValue()).get();
                if (view2 != null) {
                    int[] iArr3 = new int[i];
                    view2.getLocationOnScreen(iArr3);
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    Iterator it2 = it;
                    try {
                        int measuredWidth = view2.getMeasuredWidth();
                        iArr = iArr2;
                        try {
                            ua40 ua40Var = ua40.f;
                            jSONObject4.put("width", ua40Var.a.f(measuredWidth, context));
                            jSONObject4.put("height", ua40Var.a.f(view2.getMeasuredHeight(), context));
                            jSONObject4.put("x", ua40Var.a.f(iArr3[0] - iArr[0], context));
                            jSONObject4.put("y", ua40Var.a.f(iArr3[1] - iArr[1], context));
                            jSONObject4.put("relative_to", "ad_view");
                            jSONObject3.put("frame", jSONObject4);
                            Rect rect = new Rect();
                            if (view2.getLocalVisibleRect(rect)) {
                                jSONObject = k(context, rect);
                            } else {
                                jSONObject = new JSONObject();
                                jSONObject.put("width", 0);
                                jSONObject.put("height", 0);
                                jSONObject.put("x", ua40Var.a.f(iArr3[0] - iArr[0], context));
                                jSONObject.put("y", ua40Var.a.f(iArr3[1] - iArr[1], context));
                                jSONObject.put("relative_to", "ad_view");
                            }
                            jSONObject3.put("visible_bounds", jSONObject);
                            if (((String) entry.getKey()).equals("3010")) {
                                qa40 qa40Var = xa40.D7;
                                qb40 qb40Var = qb40.d;
                                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                                    jSONObject3.put("mediaview_graphics_matrix", view2.getMatrix().toShortString());
                                }
                                if (((Boolean) qb40Var.c.a(xa40.E7)).booleanValue()) {
                                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                                    jSONObject3.put("view_width_layout_type", l(layoutParams.width) - 1);
                                    jSONObject3.put("view_height_layout_type", l(layoutParams.height) - 1);
                                }
                                if (((Boolean) qb40Var.c.a(xa40.F7)).booleanValue()) {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(Integer.valueOf(view2.getId()));
                                    for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                        arrayList.add(Integer.valueOf(((View) parent).getId()));
                                    }
                                    jSONObject3.put("view_path", TextUtils.join("/", arrayList));
                                }
                                if (scaleType != null) {
                                    jSONObject3.put("mediaview_scale_type", scaleType.ordinal());
                                }
                            }
                            if (view2 instanceof TextView) {
                                TextView textView = (TextView) view2;
                                jSONObject3.put("text_color", textView.getCurrentTextColor());
                                jSONObject3.put("font_size", textView.getTextSize());
                                jSONObject3.put(ContentType.Text.TYPE, textView.getText());
                            }
                            jSONObject3.put("is_clickable", map2 != null && map2.containsKey(entry.getKey()) && view2.isClickable());
                            jSONObject2.put((String) entry.getKey(), jSONObject3);
                        } catch (JSONException unused) {
                            zvz.W("Unable to get asset views information");
                        }
                    } catch (JSONException unused2) {
                        iArr = iArr2;
                    }
                    it = it2;
                    iArr2 = iArr;
                    i = 2;
                }
            }
        }
        return jSONObject2;
    }

    public static JSONObject f(Context context, View view) {
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            try {
                m170 m170Var = g470.A.c;
                jSONObject.put("can_show_on_lock_screen", m170.D(view));
                boolean z = false;
                if (context != null) {
                    Object systemService = context.getSystemService("keyguard");
                    KeyguardManager keyguardManager = (systemService == null || !(systemService instanceof KeyguardManager)) ? null : (KeyguardManager) systemService;
                    if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                        z = true;
                    }
                }
                jSONObject.put("is_keyguard_locked", z);
                return jSONObject;
            } catch (JSONException unused) {
                zvz.W("Unable to get lock screen information");
            }
        }
        return jSONObject;
    }

    public static JSONObject g(View view) {
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            try {
                boolean z = true;
                if (((Boolean) qb40.d.c.a(xa40.C7)).booleanValue()) {
                    m170 m170Var = g470.A.c;
                    ViewParent parent = view.getParent();
                    while (parent != null && !(parent instanceof ScrollView)) {
                        parent = parent.getParent();
                    }
                    jSONObject.put("contained_in_scroll_view", parent != null);
                    return jSONObject;
                }
                m170 m170Var2 = g470.A.c;
                ViewParent parent2 = view.getParent();
                while (parent2 != null && !(parent2 instanceof AdapterView)) {
                    parent2 = parent2.getParent();
                }
                if ((parent2 == null ? -1 : ((AdapterView) parent2).getPositionForView(view)) == -1) {
                    z = false;
                }
                jSONObject.put("contained_in_scroll_view", z);
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0111  */
    /* JADX WARN: Code duplicated, block: B:34:0x011e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0133  */
    /* JADX WARN: Code duplicated, block: B:46:0x013b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0141 A[Catch: JSONException -> 0x0131, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0131, blocks: (B:31:0x0113, B:40:0x012d, B:48:0x0141, B:47:0x013d), top: B:59:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x015c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static JSONObject h(Context context, View view) {
        int i;
        ViewParent parent;
        String str;
        int iHashCode;
        JSONObject jSONObjectK;
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            int i2 = 1;
            try {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int[] iArr2 = {view.getMeasuredWidth(), view.getMeasuredHeight()};
                ViewParent parent2 = view.getParent();
                while (parent2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent2;
                    i = i2;
                    try {
                        iArr2[0] = Math.min(viewGroup.getMeasuredWidth(), iArr2[0]);
                        iArr2[i] = Math.min(viewGroup.getMeasuredHeight(), iArr2[i]);
                        parent2 = parent2.getParent();
                        i2 = i;
                    } catch (Exception unused) {
                        zvz.W("Unable to get native ad view bounding box");
                        parent = view.getParent();
                        if (parent != null) {
                            try {
                                str = (String) parent.getClass().getMethod("getTemplateTypeName", null).invoke(parent, null);
                            } catch (IllegalAccessException e) {
                                e = e;
                                zvz.U("Cannot access method getTemplateTypeName: ", e);
                                str = "";
                            } catch (NoSuchMethodException unused2) {
                                str = "";
                            } catch (SecurityException e2) {
                                e = e2;
                                zvz.U("Cannot access method getTemplateTypeName: ", e);
                                str = "";
                            } catch (InvocationTargetException e3) {
                                e = e3;
                                zvz.U("Cannot access method getTemplateTypeName: ", e);
                                str = "";
                            }
                        } else {
                            str = "";
                        }
                        iHashCode = str.hashCode();
                        if (iHashCode != -2066603854) {
                            if (iHashCode != 2019754500) {
                                jSONObject.put("native_template_type", 0);
                            } else {
                                jSONObject.put("native_template_type", 2);
                            }
                        } else if (str.equals("small_template")) {
                            jSONObject.put("native_template_type", i);
                        } else {
                            jSONObject.put("native_template_type", 0);
                        }
                        if (((Boolean) qb40.d.c.a(xa40.E7)).booleanValue()) {
                            try {
                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                jSONObject.put("view_width_layout_type", l(layoutParams.width) - 1);
                                jSONObject.put("view_height_layout_type", l(layoutParams.height) - 1);
                            } catch (Exception unused3) {
                                zvz.N("Unable to get native ad view layout types");
                            }
                        }
                        return jSONObject;
                    }
                }
                i = i2;
                JSONObject jSONObject2 = new JSONObject();
                int measuredWidth = view.getMeasuredWidth();
                ua40 ua40Var = ua40.f;
                sp50 sp50Var = ua40Var.a;
                sp50 sp50Var2 = ua40Var.a;
                jSONObject2.put("width", sp50Var.f(measuredWidth, context));
                jSONObject2.put("height", sp50Var2.f(view.getMeasuredHeight(), context));
                jSONObject2.put("x", sp50Var2.f(iArr[0], context));
                jSONObject2.put("y", sp50Var2.f(iArr[i], context));
                jSONObject2.put("maximum_visible_width", sp50Var2.f(iArr2[0], context));
                jSONObject2.put("maximum_visible_height", sp50Var2.f(iArr2[i], context));
                jSONObject2.put("relative_to", "window");
                jSONObject.put("frame", jSONObject2);
                Rect rect = new Rect();
                if (view.getGlobalVisibleRect(rect)) {
                    jSONObjectK = k(context, rect);
                } else {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("width", 0);
                    jSONObject3.put("height", 0);
                    jSONObject3.put("x", sp50Var2.f(iArr[0], context));
                    jSONObject3.put("y", sp50Var2.f(iArr[i], context));
                    jSONObject3.put("relative_to", "window");
                    jSONObjectK = jSONObject3;
                }
                jSONObject.put("visible_bounds", jSONObjectK);
            } catch (Exception unused4) {
                i = i2;
            }
            parent = view.getParent();
            if (parent != null) {
                str = (String) parent.getClass().getMethod("getTemplateTypeName", null).invoke(parent, null);
            } else {
                str = "";
            }
            try {
                iHashCode = str.hashCode();
                if (iHashCode != -2066603854) {
                    if (iHashCode != 2019754500 && str.equals("medium_template")) {
                        jSONObject.put("native_template_type", 2);
                    } else {
                        jSONObject.put("native_template_type", 0);
                    }
                } else if (str.equals("small_template")) {
                    jSONObject.put("native_template_type", i);
                } else {
                    jSONObject.put("native_template_type", 0);
                }
            } catch (JSONException e4) {
                zvz.U("Could not log native template signal to JSON", e4);
            }
            if (((Boolean) qb40.d.c.a(xa40.E7)).booleanValue()) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                jSONObject.put("view_width_layout_type", l(layoutParams2.width) - 1);
                jSONObject.put("view_height_layout_type", l(layoutParams2.height) - 1);
            }
        }
        return jSONObject;
    }

    public static boolean i(Context context, fp50 fp50Var) {
        yz50 yz50Var;
        if (!fp50Var.N) {
            return false;
        }
        qa40 qa40Var = xa40.G7;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        if (((Boolean) wa40Var.a(qa40Var)).booleanValue()) {
            return ((Boolean) wa40Var2.a(xa40.J7)).booleanValue();
        }
        String str = (String) wa40Var2.a(xa40.H7);
        if (str.isEmpty() || context == null) {
            return false;
        }
        String packageName = context.getPackageName();
        fe20 fe20VarE = fe20.e(new hz50(';'));
        Iterator itD = ((zz50) fe20VarE.c).d(fe20VarE, str);
        do {
            yz50Var = (yz50) itD;
            if (!yz50Var.hasNext()) {
                return false;
            }
        } while (!((String) yz50Var.next()).equals(packageName));
        return true;
    }

    public static boolean j(int i) {
        qa40 qa40Var = xa40.t3;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            return ((Boolean) qb40Var.c.a(xa40.u3)).booleanValue() || i <= 15299999;
        }
        return true;
    }

    public static JSONObject k(Context context, Rect rect) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i = rect.right - rect.left;
        ua40 ua40Var = ua40.f;
        jSONObject.put("width", ua40Var.a.f(i, context));
        int i2 = rect.bottom - rect.top;
        sp50 sp50Var = ua40Var.a;
        jSONObject.put("height", sp50Var.f(i2, context));
        jSONObject.put("x", sp50Var.f(rect.left, context));
        jSONObject.put("y", sp50Var.f(rect.top, context));
        jSONObject.put("relative_to", "self");
        return jSONObject;
    }

    public static int l(int i) {
        if (i != -2) {
            return i != -1 ? 2 : 3;
        }
        return 4;
    }
}
