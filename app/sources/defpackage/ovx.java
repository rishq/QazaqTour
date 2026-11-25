package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.RelativeLayout;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.userleap.EventName;
import com.userleap.SprigEvent;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ovx implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ovx(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, CLParsingException {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((v90) obj).h();
                break;
            case 1:
                int[] iArr = SwipeRefreshLayout.M;
                ((SwipeRefreshLayout) obj).l();
                break;
            case 2:
                b3y b3yVar = ((e3y) obj).a;
                ViewParent parent = b3yVar.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(b3yVar);
                }
                break;
            case 3:
                bbg bbgVar = ((nv2) obj).d;
                if (bbgVar != null) {
                    bbgVar.a();
                }
                break;
            case 4:
                EditText editText = (EditText) obj;
                Object systemService = editText.getContext().getSystemService("input_method");
                systemService.getClass();
                ((InputMethodManager) systemService).showSoftInput(editText, 1);
                break;
            case 5:
                zpy.g((zpy) obj);
                break;
            case 6:
                bry bryVar = (bry) obj;
                if (bryVar.f.c.b() == lbr.BACKGROUND) {
                    bryVar.b.c();
                }
                bryVar.h = null;
                break;
            case 7:
                ((th20) obj).c();
                break;
            case 8:
                ql20 ql20Var = (ql20) obj;
                if (!qp6.a.contains(ql20.class)) {
                    try {
                        WeakReference weakReference = ql20Var.b;
                        View viewX = ln1.X((Activity) weakReference.get());
                        Activity activity = (Activity) weakReference.get();
                        if (viewX != null && activity != null) {
                            for (View view : zox.a(viewX)) {
                                if (!elv.P(view)) {
                                    String strD = zox.d(view);
                                    if (strD.length() > 0 && strD.length() <= 300) {
                                        HashSet hashSet = tl20.f;
                                        String localClassName = activity.getLocalClassName();
                                        localClassName.getClass();
                                        mcj.F(view, viewX, localClassName);
                                    }
                                }
                            }
                        }
                    } catch (Exception unused) {
                        return;
                    } catch (Throwable th) {
                        qp6.a(ql20.class, th);
                        return;
                    }
                    break;
                }
                break;
            case 9:
                WebView webView = (WebView) obj;
                webView.getClass();
                webView.destroy();
                break;
            case 10:
                si30 si30Var = si30.a;
                si30.c("trackAndPresent callback timeout - forcing cleanup", ezw.WARNING, 0, 4);
                ((w04) obj).invoke();
                break;
            case 11:
                if (!((AtomicBoolean) obj).get()) {
                    si30 si30Var2 = si30.a;
                    ezw ezwVar = ezw.ERROR;
                    si30.c("Configuration timeout - no activity became available within timeout period", ezwVar, 0, 4);
                    rk30 rk30Var = zk30.p;
                    if (rk30Var != null) {
                        pi30 pi30Var = pi30.b;
                        pi30.p(rk30Var);
                    }
                    zk30.p = null;
                    si30.c("Timeout diagnostics - hasConfigured: " + zk30.H + ", webView initialized: " + (zk30.h != null), ezwVar, 0, 4);
                }
                break;
            case 12:
                ViewGroup viewGroup = (ViewGroup) obj;
                viewGroup.getClass();
                zk30.b.getClass();
                zk30.u().setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
                zk30.u().requestLayout();
                viewGroup.requestLayout();
                break;
            case 13:
                Activity activity2 = (Activity) obj;
                zk30 zk30Var = zk30.b;
                if (zk30.A(zk30Var, null, 3)) {
                    zk30.c(zk30.s, "Conversational survey blocked due to orientation");
                    zk30Var.dismissActiveSurvey();
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - zk30.I < 500) {
                        si30 si30Var3 = si30.a;
                        si30.c("Survey presentation (via trackAndPresent) debounced - too soon after last presentation", ezw.WARNING, 0, 4);
                    } else {
                        zk30.I = jCurrentTimeMillis;
                        zk30.s().removeCallbacks(zk30.N);
                        oi30 oi30Var = zk30.q;
                        if (oi30Var != null) {
                            try {
                                oi30Var.b = true;
                                ai3 ai3Var = oi30Var.c;
                                if (ai3Var != null) {
                                    ai3Var.dismiss();
                                }
                            } catch (Exception e) {
                                si30 si30Var4 = si30.a;
                                si30.c(rr4.l("Error dismissing existing survey in trackAndPresent: ", e.getMessage()), ezw.WARNING, 0, 4);
                            }
                        }
                        zk30.q = null;
                        oi30 oi30Var2 = new oi30(activity2);
                        zk30.q = oi30Var2;
                        oi30Var2.l();
                        zk30.b.getClass();
                        Integer num = zk30.s;
                        JSONObject jSONObject = new JSONObject();
                        if (num != null) {
                            jSONObject.put("survey.id", num.intValue());
                        }
                        si30 si30Var5 = si30.a;
                        EventName eventName = EventName.SURVEY_APPEARED;
                        eventName.getClass();
                        si30Var5.a(new SprigEvent(eventName, jSONObject));
                    }
                }
                break;
            default:
                try {
                    Activity activity3 = (Activity) ((WeakReference) obj).get();
                    if (activity3 == null) {
                        si30 si30Var6 = si30.a;
                        si30.c("Activity no longer available after cleanup delay.", ezw.ERROR, 0, 4);
                        zk30.b.getClass();
                        zk30.c(zk30.s, "Activity no longer available");
                    } else {
                        zk30 zk30Var2 = zk30.b;
                        zk30Var2.getClass();
                        if (!zk30.h(activity3)) {
                            si30 si30Var7 = si30.a;
                            si30.c("Survey presentation blocked by final validation.", ezw.ERROR, 0, 4);
                            zk30.c(zk30.s, "Survey presentation precondition not met");
                        } else if (!zk30.t) {
                            si30 si30Var8 = si30.a;
                            si30.c("Survey no longer ready after delay, aborting presentation.", ezw.WARNING, 0, 4);
                            zk30.c(zk30.s, "Survey no longer ready after delay");
                        } else if (zk30.A(zk30Var2, null, 3)) {
                            zk30.c(zk30.s, "Conversational survey blocked due to orientation");
                            zk30Var2.dismissActiveSurvey();
                        } else {
                            oi30 oi30Var3 = zk30.q;
                            if (oi30Var3 != null && oi30Var3.j()) {
                                si30 si30Var9 = si30.a;
                                si30.c("Survey sheet already exists and is added - this shouldn't happen after cleanup", ezw.ERROR, 0, 4);
                            }
                            oi30 oi30Var4 = zk30.q;
                            if (oi30Var4 != null) {
                                try {
                                    oi30Var4.b = true;
                                    ai3 ai3Var2 = oi30Var4.c;
                                    if (ai3Var2 != null) {
                                        ai3Var2.dismiss();
                                    }
                                } catch (Exception e2) {
                                    si30 si30Var10 = si30.a;
                                    si30.c("Error dismissing existing survey: " + e2.getMessage(), ezw.WARNING, 0, 4);
                                }
                            }
                            zk30.q = null;
                            zk30.b.getClass();
                            zk30.s().removeCallbacks(zk30.N);
                            oi30 oi30Var5 = new oi30(activity3);
                            zk30.q = oi30Var5;
                            oi30Var5.l();
                            Integer num2 = zk30.s;
                            JSONObject jSONObject2 = new JSONObject();
                            if (num2 != null) {
                                jSONObject2.put("survey.id", num2.intValue());
                            }
                            si30 si30Var11 = si30.a;
                            EventName eventName2 = EventName.SURVEY_APPEARED;
                            eventName2.getClass();
                            si30Var11.a(new SprigEvent(eventName2, jSONObject2));
                            si30.c("Survey sheet shown", null, 0, 6);
                        }
                    }
                } catch (Exception e3) {
                    dl30 dl30Var = zk30.n;
                    String message = e3.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    dl30.i(dl30Var, "Error presenting survey after cleanup", null, message, lza.b(e3), 50);
                    si30 si30Var12 = si30.a;
                    si30.c(rr4.l("Error presenting survey after cleanup: ", e3.getMessage()), ezw.ERROR, 0, 4);
                    zk30.b.getClass();
                    zk30.c(zk30.s, "Error presenting survey after cleanup");
                }
                break;
        }
    }
}
