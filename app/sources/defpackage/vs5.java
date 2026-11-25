package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.TransitionDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.connections.connectpage.ConnectionsFragment;
import com.alltrails.byot.ui.CustomRouteEditorActivity;
import java.lang.reflect.Method;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class vs5 implements p61, np00, e710, gw6, gb30, e7c {
    public /* synthetic */ vs5() {
    }

    public static jnt b(jnt jntVar, List list, Map map, Map map2, xr10 xr10Var, long j, xkt xktVar, Context context) {
        jntVar.getClass();
        list.getClass();
        map.getClass();
        map2.getClass();
        xr10Var.getClass();
        xktVar.getClass();
        context.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fet fetVar = (fet) it.next();
            vkt vktVarJ = j(jntVar, fetVar, xktVar.a);
            boolean z = xktVar.b;
            wq10 user = fetVar.getUser();
            emt emtVarQ = aij.Q(fetVar, j, z, vktVarJ, user != null ? (uz5) xr10Var.get(Long.valueOf(user.getRemoteId())) : null, context, map2, map);
            linkedHashMap.put(Long.valueOf(emtVarQ.a.a), emtVarQ);
        }
        return new jnt(linkedHashMap);
    }

    public static kt8 g(od10 od10Var, boolean z) {
        boolean zE;
        od10Var.getClass();
        if (od10Var instanceof kt8) {
            return (kt8) od10Var;
        }
        od10Var.c0();
        if ((od10Var.c0().C() instanceof t310) || (od10Var instanceof r0n)) {
            do4 do4VarC = od10Var.c0().C();
            u310 u310Var = do4VarC instanceof u310 ? (u310) do4VarC : null;
            zE = true;
            if (u310Var == null || u310Var.n) {
                zE = (z && (od10Var.c0().C() instanceof t310)) ? t410.e(od10Var) : true ^ v5g.R(w2l.q.c1(), bb20.h0(od10Var), w210.d);
            }
        } else {
            zE = false;
        }
        if (!zE) {
            return null;
        }
        if (od10Var instanceof zad) {
            zad zadVar = (zad) od10Var;
            Intrinsics.f(zadVar.c.c0(), zadVar.d.c0());
        }
        return new kt8(bb20.h0(od10Var).h0(false), z);
    }

    public static ConnectionsFragment h(boolean z) {
        ConnectionsFragment connectionsFragment = new ConnectionsFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("connections_config", v36.b);
        bundle.putBoolean("showSearchOnStart", z);
        connectionsFragment.setArguments(bundle);
        return connectionsFragment;
    }

    public static Intent i(Context context, mg0 mg0Var, u8h u8hVar, cc7 cc7Var, int i) {
        int i2 = CustomRouteEditorActivity.z;
        if ((i & 8) != 0) {
            cc7Var = null;
        }
        y9a y9aVar = y9a.b;
        context.getClass();
        mg0Var.getClass();
        u8hVar.getClass();
        xzo xzoVar = u8hVar.b;
        y9aVar.getClass();
        Intent intent = new Intent(context, (Class<?>) CustomRouteEditorActivity.class);
        intent.putExtra("custom_route_entry_point", mg0Var);
        int i3 = uad.t;
        intent.putExtra("FlexMap.is_location_enabled", false);
        String string = UUID.randomUUID().toString();
        string.getClass();
        intent.putExtra("custom_route_editor_session_id", string);
        vie vieVar = (vie) CollectionsKt.firstOrNull(y9aVar);
        if (vieVar != null) {
            fgh fghVarB = tos.b(vie.class);
            KTypeProjection.c.getClass();
            intent.putExtra("custom_route_starting_points_key", u8hVar.c(jq6.i0(xzoVar, tos.c(List.class, mgh.a(fghVarB))), y9aVar));
            intent.putExtra("FlexMap.center_point", new pc4(a.c(vieVar)));
        }
        if (cc7Var != null) {
            if (cc7Var instanceof yb7) {
                intent.putExtra("custom_route_init_with_action_key", u8hVar.c(jq6.i0(xzoVar, tos.b(yb7.class)), cc7Var));
                if ((cc7Var instanceof ub7) || (cc7Var instanceof xb7) || (cc7Var instanceof nb7) || (cc7Var instanceof cb7)) {
                    intent.putExtra("custom_route_verified_route_title_prefix_key", context.getString(R.string.custom_routes_verified_route_title_prefix));
                    return intent;
                }
            } else {
                if (!(cc7Var instanceof bc7)) {
                    k530.a();
                    return null;
                }
                bc7 bc7Var = (bc7) cc7Var;
                List list = bc7Var.b;
                if (list != null) {
                    intent.putExtra("FlexMap.center_point", new pc4(list));
                }
                gf30 gf30Var = bc7Var.c;
                if (gf30Var != null) {
                    intent.putExtra("FlexMap.zoom_level", gf30Var.a);
                }
            }
        }
        return intent;
    }

    public static vkt j(jnt jntVar, fet fetVar, boolean z) {
        String language;
        String str;
        String str2;
        String str3;
        emt emtVar = (emt) jntVar.b.get(Long.valueOf(fetVar.getRemoteId()));
        if (emtVar != null) {
            dot dotVarB = tht.b(fetVar);
            vkt vktVar = emtVar.n;
            String commentOriginal = fetVar.getCommentOriginal();
            return vkt.a(vktVar, commentOriginal == null ? "" : commentOriginal, null, (dotVarB == null || (str3 = dotVarB.b) == null) ? "" : str3, null, false, 246);
        }
        List<dot> replies = fetVar.getReplies();
        dot dotVar = null;
        Object next = null;
        if (replies != null) {
            Iterator<T> it = replies.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    String str4 = ((dot) next).e;
                    do {
                        Object next2 = it.next();
                        String str5 = ((dot) next2).e;
                        if (str4.compareTo(str5) < 0) {
                            next = next2;
                            str4 = str5;
                        }
                    } while (it.hasNext());
                }
            }
            dotVar = (dot) next;
        }
        boolean z2 = false;
        if (!z) {
            String commentLocale = fetVar.getCommentLocale();
            if (commentLocale == null || (language = Locale.forLanguageTag(commentLocale).getLanguage()) == null) {
                Locale locale = Locale.getDefault();
                locale.getClass();
                language = locale.getLanguage();
                language.getClass();
            }
            Locale locale2 = Locale.getDefault();
            locale2.getClass();
            boolean zEquals = language.equals(locale2.getLanguage());
            if (q6c.r(fetVar.getCommentOriginal()) && !zEquals) {
                z2 = true;
            }
        }
        boolean z3 = z2;
        String commentOriginal2 = fetVar.getCommentOriginal();
        return new vkt(commentOriginal2 == null ? "" : commentOriginal2, null, (dotVar == null || (str2 = dotVar.d) == null) ? "" : str2, (dotVar == null || (str = dotVar.b) == null) ? "" : str, z3, b610.DisplayOriginalText, false);
    }

    public static jnt l(jnt jntVar, long j, emt emtVar) {
        LinkedHashMap linkedHashMap = jntVar.b;
        linkedHashMap.put(Long.valueOf(j), emtVar);
        return new jnt(linkedHashMap);
    }

    @Override // defpackage.e7c
    public jbz I(int i, int i2) {
        return new eh9();
    }

    @Override // defpackage.np00
    public boolean a(Object obj, tc3 tc3Var) {
        Drawable drawable = (Drawable) obj;
        View view = tc3Var.b;
        Drawable drawable2 = ((ImageView) view).getDrawable();
        if (drawable2 == null) {
            drawable2 = new ColorDrawable(0);
        }
        TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{drawable2, drawable});
        transitionDrawable.setCrossFadeEnabled(false);
        transitionDrawable.startTransition(300);
        ((ImageView) view).setImageDrawable(transitionDrawable);
        return true;
    }

    public String c(Method method, int i) {
        return "parameter #" + (i + 1);
    }

    public rie d(vie vieVar, double d) {
        vieVar.getClass();
        vie vieVarD = qyx.d(qyx.d(vieVar, d, 270.0d), d, 0.0d);
        double d2 = d * 2.0d;
        vie vieVarD2 = qyx.d(vieVarD, d2, 90.0d);
        vie vieVarD3 = qyx.d(vieVarD2, d2, 180.0d);
        return new rie(vieVarD, vieVarD2, qyx.d(vieVarD3, d2, 270.0d), vieVarD3);
    }

    public Object e(Class cls, Object obj, Method method, Object[] objArr) {
        throw new AssertionError();
    }

    public boolean f(Method method) {
        return false;
    }

    @Override // defpackage.gb30
    public cc3 k(String str, l13 l13Var, EnumMap enumMap) {
        gb30 px9Var;
        byte b = 2;
        byte b2 = 1;
        byte b3 = 0;
        switch (lel.a[l13Var.ordinal()]) {
            case 1:
                px9Var = new px9(b2);
                break;
            case 2:
                px9Var = new px9(b);
                break;
            case 3:
                px9Var = new px9(b3);
                break;
            case 4:
                px9Var = new ymg((byte) 29);
                break;
            case 5:
                px9Var = new sx5();
                break;
            case 6:
                px9Var = new p7g(b);
                break;
            case 7:
                px9Var = new p7g((byte) 3);
                break;
            case 8:
                px9Var = new p7g(b2);
                break;
            case 9:
                px9Var = new p7g(b3);
                break;
            case 10:
                px9Var = new ir5();
                break;
            case 11:
                px9Var = new as4();
                break;
            case 12:
                px9Var = new pv5();
                break;
            case 13:
                px9Var = new s2l();
                break;
            default:
                k530.l("No encoder available for format ".concat(String.valueOf(l13Var)));
                return null;
        }
        return px9Var.k(str, l13Var, enumMap);
    }

    @Override // defpackage.e710
    public d710 r(ue3 ue3Var, Object obj) {
        wzs wzsVar = (wzs) obj;
        ue3Var.getClass();
        wzsVar.getClass();
        vq10 vq10Var = wzsVar.b.m;
        Long lValueOf = vq10Var != null ? Long.valueOf(vq10Var.a) : null;
        return (lValueOf == null || !ue3Var.b(lValueOf.longValue())) ? c710.a : b710.a;
    }

    @Override // defpackage.p61
    public void t(Object obj) {
    }

    public vs5(qyx qyxVar) {
    }

    @Override // defpackage.e7c
    public void E() {
    }

    @Override // defpackage.e7c
    public void m(vav vavVar) {
    }
}
