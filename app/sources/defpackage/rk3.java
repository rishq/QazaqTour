package defpackage;

import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.alltrails.alltrails.R;
import com.braze.models.inappmessage.IInAppMessage;
import com.braze.models.inappmessage.MessageButton;
import com.braze.ui.inappmessage.InAppMessageOperation;
import com.braze.ui.inappmessage.listeners.IInAppMessageManagerListener;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rk3 implements IInAppMessageManagerListener {
    public final tfj a;
    public final hz0 b;
    public final ykg c;
    public final td8 d;
    public final fu3 e;
    public final to6 f;

    public rk3(tfj tfjVar, hz0 hz0Var, ykg ykgVar, td8 td8Var, ga6 ga6Var, fu3 fu3Var, to6 to6Var) {
        tfjVar.getClass();
        hz0Var.getClass();
        td8Var.getClass();
        fu3Var.getClass();
        to6Var.getClass();
        this.a = tfjVar;
        this.b = hz0Var;
        this.c = ykgVar;
        this.d = td8Var;
        this.e = fu3Var;
        this.f = to6Var;
    }

    @Override // com.braze.ui.inappmessage.listeners.IInAppMessageManagerListener
    public final void afterInAppMessageViewClosed(IInAppMessage iInAppMessage) {
        iInAppMessage.getClass();
        tfj.b(this.a, "BrazeInAppMessageHandler", "afterInAppMessageViewClosed", null, 12);
    }

    @Override // com.braze.ui.inappmessage.listeners.IInAppMessageManagerListener
    public final void afterInAppMessageViewOpened(View view, IInAppMessage iInAppMessage) {
        view.getClass();
        iInAppMessage.getClass();
        tfj tfjVar = this.a;
        tfj.b(tfjVar, "BrazeInAppMessageHandler", "afterInAppMessageViewOpened", null, 12);
        String str = iInAppMessage.getExtras().get("braze_promo_upsell_deeplink");
        fu3 fu3Var = this.e;
        fu3Var.getClass();
        if (str != null) {
            Uri uri = Uri.parse(str);
            uri.getClass();
            ofy ofyVar = fu3Var.c;
            String string = uri.toString();
            string.getClass();
            String strQ = c.q(string, "alltrailsalpha://", "alltrails://", false);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            queryParameterNames.getClass();
            Set<String> set = queryParameterNames;
            int iA = rjk.a(jz4.q(10, set));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (Object obj : set) {
                String queryParameter = uri.getQueryParameter((String) obj);
                if (queryParameter == null) {
                    queryParameter = "";
                }
                linkedHashMap.put(obj, queryParameter);
            }
            String key = qj10.Hash.getKey();
            if (linkedHashMap.containsKey(qj10.CampaignId.getKey()) && linkedHashMap.containsKey(key)) {
                try {
                    String str2 = StringsKt.n0(StringsKt.j0(strQ, "alltrails://", strQ), "&" + key + "=") + fu3Var.a;
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    byte[] bytes = str2.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    BigInteger bigInteger = new BigInteger(1, messageDigest.digest(bytes));
                    String str3 = (String) linkedHashMap.get(key);
                    if (!bigInteger.equals(str3 != null ? new BigInteger(str3, CharsKt.checkRadix(16)) : null)) {
                        tfj.k(ofyVar.a(), "CachePromotionImpl", "Hash mismatch: " + strQ, null, null, null, 28);
                        linkedHashMap = null;
                    }
                } catch (Exception unused) {
                    tfj.k(ofyVar.a(), "CachePromotionImpl", fbu.h(uri, "Error validating hash for link: "), new RuntimeException("Invalid link hash"), null, null, 24);
                }
            } else {
                linkedHashMap = null;
            }
            if (linkedHashMap != null) {
                fu3Var.b.f(linkedHashMap);
            }
        }
        String str4 = iInAppMessage.getExtras().get("campaign_name");
        if (str4 == null) {
            str4 = null;
        }
        this.b.b(new tk3(str4));
        WebView webView = (WebView) view.findViewById(R.id.com_braze_inappmessage_html_full_webview);
        if (webView != null) {
            webView.getSettings().setMediaPlaybackRequiresUserGesture(false);
        } else {
            tfj.b(tfjVar, "BrazeInAppMessageHandler", "afterInAppMessageViewOpened - Webview not found", null, 12);
        }
    }

    @Override // com.braze.ui.inappmessage.listeners.IInAppMessageManagerListener
    public final InAppMessageOperation beforeInAppMessageDisplayed(IInAppMessage iInAppMessage) {
        vk3 vk3Var;
        wll wllVar;
        r5r r5rVar;
        Object next;
        iInAppMessage.getClass();
        Continuation continuation = null;
        tfj.b(this.a, "BrazeInAppMessageHandler", "beforeInAppMessageDisplayed", null, 12);
        xgg xggVar = (xgg) gn1.U(h.b, new l0(this, continuation, (byte) 22));
        String str = iInAppMessage.getExtras().get("braze_iam_type");
        if (str != null) {
            vk3.Companion.getClass();
            Iterator<E> it = vk3.getEntries().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.f(((vk3) next).getBrazeValue(), str));
            vk3Var = (vk3) next;
            if (vk3Var == null) {
                vk3Var = vk3.Unknown;
            }
        } else {
            vk3Var = vk3.Unknown;
        }
        vk3Var.getClass();
        xggVar.getClass();
        if (xggVar == xgg.None) {
            r5rVar = r5r.PrioritizeBraze;
        } else {
            wll.Companion.getClass();
            switch (ull.a[xggVar.ordinal()]) {
                case 1:
                    wllVar = wll.FeaturePaywallUpsell;
                    break;
                case 2:
                    wllVar = wll.BehaviorContextualUpsell;
                    break;
                case 3:
                    wllVar = wll.BehaviorContextualUpsell;
                    break;
                case 4:
                    wllVar = wll.BehaviorContextualUpsell;
                    break;
                case 5:
                    wllVar = wll.ProductIntro;
                    break;
                case 6:
                    wllVar = wll.GenericUpsell;
                    break;
                case 7:
                    wllVar = wll.Unknown;
                    break;
                default:
                    k530.a();
                    return null;
            }
            Map map = e9t.a;
            int size = map.size();
            Integer num = (Integer) map.get(vk3Var);
            int iIntValue = num != null ? num.intValue() : size;
            Integer num2 = (Integer) map.get(wllVar);
            if (num2 != null) {
                size = num2.intValue();
            }
            r5rVar = iIntValue < size ? r5r.PrioritizeBraze : r5r.PrioritizeNative;
        }
        int i = qk3.a[r5rVar.ordinal()];
        byte b = 1;
        if (i == 1) {
            ln1.f0(this.f, null, null, new le3(this, xggVar, continuation, b), 3);
            return InAppMessageOperation.DISPLAY_NOW;
        }
        if (i == 2) {
            return InAppMessageOperation.DISPLAY_LATER;
        }
        k530.a();
        return null;
    }

    @Override // com.braze.ui.inappmessage.listeners.IInAppMessageManagerListener
    public final void beforeInAppMessageViewClosed(View view, IInAppMessage iInAppMessage) {
        view.getClass();
        iInAppMessage.getClass();
        tfj.b(this.a, "BrazeInAppMessageHandler", "beforeInAppMessageViewClosed", null, 12);
    }

    @Override // com.braze.ui.inappmessage.listeners.IInAppMessageManagerListener
    public final void beforeInAppMessageViewOpened(View view, IInAppMessage iInAppMessage) {
        view.getClass();
        iInAppMessage.getClass();
        tfj.b(this.a, "BrazeInAppMessageHandler", "beforeInAppMessageViewOpened", null, 12);
    }

    @Override // com.braze.ui.inappmessage.listeners.IInAppMessageManagerListener
    public final boolean onInAppMessageButtonClicked(IInAppMessage iInAppMessage, MessageButton messageButton) {
        iInAppMessage.getClass();
        messageButton.getClass();
        tfj.b(this.a, "BrazeInAppMessageHandler", "onInAppMessageButtonClicked", null, 12);
        this.b.b(new pk3());
        return false;
    }

    @Override // com.braze.ui.inappmessage.listeners.IInAppMessageManagerListener
    public final boolean onInAppMessageClicked(IInAppMessage iInAppMessage) {
        iInAppMessage.getClass();
        tfj.b(this.a, "BrazeInAppMessageHandler", "onInAppMessageClicked", null, 12);
        return false;
    }

    @Override // com.braze.ui.inappmessage.listeners.IInAppMessageManagerListener
    public final void onInAppMessageDismissed(IInAppMessage iInAppMessage) {
        iInAppMessage.getClass();
        tfj.b(this.a, "BrazeInAppMessageHandler", "onInAppMessageDismissed", null, 12);
    }
}
