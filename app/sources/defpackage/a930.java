package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.work.impl.WorkDatabase;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class a930 {
    public static final gh5 b;
    public static final gh5 c;
    public static final gh5 d;
    public static final float[] e;
    public static final long[] f;
    public static final Object g;
    public static final pq8 h;
    public static final u4u i;

    static {
        final byte b2 = 0;
        b = new gh5(false, -662396054, new vh5(b2));
        c = new gh5(false, 100902913, new a4e() { // from class: wh5
            @Override // defpackage.a4e
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                byte b3 = b2;
                l7l l7lVar = l7l.b;
                exh exhVar = (exh) obj;
                ((Integer) obj2).getClass();
                rk5 rk5Var = (rk5) obj3;
                Integer num = (Integer) obj4;
                switch (b3) {
                    case 0:
                        int iIntValue = num.intValue();
                        exhVar.getClass();
                        wce wceVar = (wce) rk5Var;
                        if (wceVar.t0(iIntValue & 1, (iIntValue & 129) != 128)) {
                            zfx.b.getClass();
                            jq6.e(ut3.H0(l7lVar, y29.E, 0.0f, 2), wceVar, 0);
                        } else {
                            wceVar.w0();
                        }
                        break;
                    default:
                        int iIntValue2 = num.intValue();
                        exhVar.getClass();
                        wce wceVar2 = (wce) rk5Var;
                        if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 129) != 128)) {
                            bx9 bx9Var = biw.a;
                            jy9 jy9Var = jy9.G;
                            o7l o7lVarR = phw.r(l7lVar, 100.0f);
                            zfx.b.getClass();
                            jy9Var.F(phw.g(o7lVarR, y29.I), y29.C, false, wceVar2, 0, 4);
                        } else {
                            wceVar2.w0();
                        }
                        break;
                }
                return Unit.a;
            }
        });
        final byte b3 = 1;
        d = new gh5(false, -408279059, new a4e() { // from class: wh5
            @Override // defpackage.a4e
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                byte b4 = b3;
                l7l l7lVar = l7l.b;
                exh exhVar = (exh) obj;
                ((Integer) obj2).getClass();
                rk5 rk5Var = (rk5) obj3;
                Integer num = (Integer) obj4;
                switch (b4) {
                    case 0:
                        int iIntValue = num.intValue();
                        exhVar.getClass();
                        wce wceVar = (wce) rk5Var;
                        if (wceVar.t0(iIntValue & 1, (iIntValue & 129) != 128)) {
                            zfx.b.getClass();
                            jq6.e(ut3.H0(l7lVar, y29.E, 0.0f, 2), wceVar, 0);
                        } else {
                            wceVar.w0();
                        }
                        break;
                    default:
                        int iIntValue2 = num.intValue();
                        exhVar.getClass();
                        wce wceVar2 = (wce) rk5Var;
                        if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 129) != 128)) {
                            bx9 bx9Var = biw.a;
                            jy9 jy9Var = jy9.G;
                            o7l o7lVarR = phw.r(l7lVar, 100.0f);
                            zfx.b.getClass();
                            jy9Var.F(phw.g(o7lVarR, y29.I), y29.C, false, wceVar2, 0, 4);
                        } else {
                            wceVar2.w0();
                        }
                        break;
                }
                return Unit.a;
            }
        });
        byte b4 = 2;
        new gh5(false, 495978062, new oh5(b4));
        new gh5(false, -224338739, new oh5((byte) 3));
        e = new float[]{1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f};
        f = new long[]{-6499023860262858360L, -3512093806901185046L, -9112587656954322510L, -6779048552765515233L, -3862124672529506138L, -215969822234494768L, -7052510166537641086L, -4203951689744663454L, -643253593753441413L, -7319562523736982739L, -4537767136243840520L, -1060522901877412746L, -7580355841314464822L, -4863758783215693124L, -1468012460592228501L, -7835036815511224669L, -5182110000961642932L, -1865951482774665761L, -8083748704375247957L, -5492999862041672042L, -2254563809124702148L, -8326631408344020699L, -5796603242002637969L, -2634068034075909558L, -8563821548938525330L, -6093090917745768758L, -3004677628754823043L, -8795452545612846258L, -6382629663588669919L, -3366601061058449494L, -9021654690802612790L, -6665382345075878084L, -3720041912917459700L, -38366372719436721L, -6941508010590729807L, -4065198994811024355L, -469812725086392539L, -7211161980820077193L, -4402266457597708587L, -891147053569747830L, -7474495936122174250L, -4731433901725329908L, -1302606358729274481L, -7731658001846878407L, -5052886483881210105L, -1704422086424124727L, -7982792831656159810L, -5366805021142811859L, -2096820258001126919L, -8228041688891786181L, -5673366092687344822L, -2480021597431793123L, -8467542526035952558L, -5972742139117552794L, -2854241655469553088L, -8701430062309552536L, -6265101559459552766L, -3219690930897053053L, -8929835859451740015L, -6550608805887287114L, -3576574988931720989L, -9152888395723407474L, -6829424476226871438L, -3925094576856201394L, -294682202642863838L, -7101705404292871755L, -4265445736938701790L, -720121152745989333L, -7367604748107325189L, -4597819916706768583L, -1135588877456072824L, -7627272076051127371L, -4922404076636521310L, -1541319077368263733L, -7880853450996246689L, -5239380795317920458L, -1937539975720012668L, -8128491512466089774L, -5548928372155224313L, -2324474446766642487L, -8370325556870233411L, -5851220927660403859L, -2702340141148116920L, -8606491615858654931L, -6146428501395930760L, -3071349608317525546L, -8837122532839535322L, -6434717147622031249L, -3431710416100151157L, -9062348037703676329L, -6716249028702207507L, -3783625267450371480L, -117845565885576446L, -6991182506319567135L, -4127292114472071014L, -547429124662700864L, -7259672230555269896L, -4462904269766699466L, -966944318780986428L, -7521869226879198374L, -4790650515171610063L, -1376627125537124675L, -7777920981101784778L, -5110715207949843068L, -1776707991509915931L, -8027971522334779313L, -5423278384491086237L, -2167411962186469893L, -8272161504007625539L, -5728515861582144020L, -2548958808550292121L, -8510628282985014432L, -6026599335303880135L, -2921563150702462265L, -8743505996830120772L, -6317696477610263061L, -3285434578585440922L, -8970925639256982432L, -6601971030643840136L, -3640777769877412266L, -9193015133814464522L, -6879582898840692749L, -3987792605123478032L, -373054737976959636L, -7150688238876681629L, -4326674280168464132L, -796656831783192261L, -7415439547505577019L, -4657613415954583370L, -1210330751515841308L, -7673985747338482674L, -4980796165745715438L, -1614309188754756393L, -7926472270612804602L, -5296404319838617848L, -2008819381370884406L, -8173041140997884610L, -5604615407819967859L, -2394083241347571919L, -8413831053483314306L, -5905602798426754978L, -2770317479606055818L, -8648977452394866743L, -6199535797066195524L, -3137733727905356501L, -8878612607581929669L, -6486579741050024183L, -3496538657885142324L, -9102865688819295809L, -6766896092596731857L, -3846934097318526917L, -196981603220770742L, -7040642529654063570L, -4189117143640191558L, -624710411122851544L, -7307973034592864071L, -4523280274813692185L, -1042414325089727327L, -7569037980822161435L, -4849611457600313890L, -1450328303573004458L, -7823984217374209643L, -5168294253290374149L, -1848681798185579782L, -8072955151507069220L, -5479507920956448621L, -2237698882768172872L, -8316090829371189901L, -5783427518286599473L, -2617598379430861437L, -8553528014785370254L, -6080224000054324913L, -2988593981640518238L, -8785400266166405755L, -6370064314280619289L, -3350894374423386208L, -9011838011655698236L, -6653111496142234891L, -3704703351750405709L, -19193171260619233L, -6929524759678968877L, -4050219931171323192L, -451088895536766085L, -7199459587351560659L, -4387638465762062920L, -872862063775190746L, -7463067817500576073L, -4717148753448332187L, -1284749923383027329L, -7720497729755473937L, -5038936143766954517L, -1686984161281305242L, -7971894128441897632L, -5353181642124984136L, -2079791034228842266L, -8217398424034108273L, -5660062011615247437L, -2463391496091671392L, -8457148712698376476L, -5959749872445582691L, -2838001322129590460L, -8691279853972075893L, -6252413799037706963L, -3203831230369745799L, -8919923546622172981L, -6538218414850328322L, -3561087000135522498L, -9143208402725783417L, -6817324484979841368L, -3909969587797413806L, -275775966319379353L, -7089889006590693952L, -4250675239810979535L, -701658031336336515L, -7356065297226292178L, -4583395603105477319L, -1117558485454458744L, -7616003081050118571L, -4908317832885260310L, -1523711272679187483L, -7869848573065574033L, -5225624697904579637L, -1920344853953336643L, -8117744561361917258L, -5535494683275008668L, -2307682335666372931L, -8359830487432564938L, -5838102090863318269L, -2685941595151759932L, -8596242524610931813L, -6133617137336276863L, -3055335403242958174L, -8827113654667930715L, -6422206049907525490L, -3416071543957018958L, -9052573742614218705L, -6704031159840385477L, -3768352931373093942L, -98755145788979524L, -6979250993759194058L, -4112377723771604669L, -528786136287117932L, -7248020362820530564L, -4448339435098275301L, -948738275445456222L, -7510490449794491995L, -4776427043815727089L, -1358847786342270957L, -7766808894105001205L, -5096825099203863602L, -1759345355577441598L, -8017119874876982855L, -5409713825168840664L, -2150456263033662926L, -8261564192037121185L, -5715269221619013577L, -2532400508596379068L, -8500279345513818773L, -6013663163464885563L, -2905392935903719049L, -8733399612580906262L, -6305063497298744923L, -3269643353196043250L, -8961056123388608887L, -6589634135808373205L, -3625356651333078602L, -9183376934724255983L, -6867535149977932074L, -3972732919045027189L, -354230130378896082L, -7138922859127891907L, -4311967555482476980L, -778273425925708321L, -7403949918844649557L, -4643251380128424042L, -1192378206733142148L, -7662765406849295699L, -4966770740134231719L, -1596777406740401745L, -7915514906853832947L, -5282707615139903279L, -1991698500497491195L, -8162340590452013853L, -5591239719637629412L, -2377363631119648861L, -8403381297090862394L, -5892540602936190089L, -2753989735242849707L, -8638772612167862923L, -6186779746782440750L, -3121788665050663033L, -8868646943297746252L, -6474122660694794911L, -3480967307441105734L, -9093133594791772940L, -6754730975062328271L, -3831727700400522434L, -177973607073265139L, -7028762532061872568L, -4174267146649952806L, -606147914885053103L, -7296371474444240046L, -4508778324627912153L, -1024286887357502287L, -7557708332239520786L, -4835449396872013078L, -1432625727662628443L, -7812920107430224633L, -5154464115860392887L, -1831394126398103205L, -8062150356639896359L, -5466001927372482545L, -2220816390788215277L, -8305539271883716405L, -5770238071427257602L, -2601111570856684098L, -8543223759426509417L, -6067343680855748868L, -2972493582642298180L, -8775337516792518219L, -6357485877563259869L, -3335171328526686933L, -9002011107970261189L, -6640827866535438582L, -3689348814741910324L, Long.MIN_VALUE, -6917529027641081856L, -4035225266123964416L, -432345564227567616L, -7187745005283311616L, -4372995238176751616L, -854558029293551616L, -7451627795949551616L, -4702848726509551616L, -1266874889709551616L, -7709325833709551616L, -5024971273709551616L, -1669528073709551616L, -7960984073709551616L, -5339544073709551616L, -2062744073709551616L, -8206744073709551616L, -5646744073709551616L, -2446744073709551616L, -8446744073709551616L, -5946744073709551616L, -2821744073709551616L, -8681119073709551616L, -6239712823709551616L, -3187955011209551616L, -8910000909647051616L, -6525815118631426616L, -3545582879861895366L, -9133518327554766460L, -6805211891016070171L, -3894828845342699810L, -256850038250986858L, -7078060301547948643L, -4235889358507547899L, -683175679707046970L, -7344513827457986212L, -4568956265895094861L, -1099509313941480672L, -7604722348854507276L, -4894216917640746191L, -1506085128623544835L, -7858832233030797378L, -5211854272861108819L, -1903131822648998119L, -8106986416796705681L, -5522047002568494197L, -2290872734783229842L, -8349324486880600507L, -5824969590173362730L, -2669525969289315508L, -8585982758446904049L, -6120792429631242157L, -3039304518611664792L, -8817094351773372351L, -6409681921289327535L, -3400416383184271515L, -9042789267131251553L, -6691800565486676537L, -3753064688430957767L, -79644842111309304L, -6967307053960650171L, -4097447799023424810L, -510123730351893109L, -7236356359111015049L, -4433759430461380907L, -930513269649338230L, -7499099821171918250L, -4762188758037509908L, -1341049929119499481L, -7755685233340769032L, -5082920523248573386L, -1741964635633328828L, -8006256924911912374L, -5396135137712502563L, -2133482903713240300L, -8250955842461857044L, -5702008784649933400L, -2515824962385028846L, -8489919629131724885L, -6000713517987268202L, -2889205879056697349L, -8723282702051517699L, -6292417359137009220L, -3253835680493873621L, -8951176327949752869L, -6577284391509803182L, -3609919470959866074L, -9173728696990998152L, -6855474852811359786L, -3957657547586811828L, -335385916056126881L, -7127145225176161157L, -4297245513042813542L, -759870872876129024L, -7392448323188662496L, -4628874385558440216L, -1174406963520662366L, -7651533379841495835L, -4952730706374481889L, -1579227364540714458L, -7904546130479028392L, -5268996644671397586L, -1974559787411859078L, -8151628894773493780L, -5577850100039479321L, -2360626606621961247L, -8392920656779807636L, -5879464802547371641L, -2737644984756826647L, -8628557143114098510L, -6174010410465235234L, -3105826994654156138L, -8858670899299929442L, -6461652605697523899L, -3465379738694516970L, -9083391364325154962L, -6742553186979055799L, -3816505465296431844L, -158945813193151901L, -7016870160886801794L, -4159401682681114339L, -587566084924005019L, -7284757830718584993L, -4494261269970843337L, -1006140569036166268L, -7546366883288685774L, -4821272585683469313L, -1414904713676948737L, -7801844473689174817L, -5140619573684080617L, -1814088448677712867L, -8051334308064652398L, -5452481866653427593L, -2203916314889396588L, -8294976724446954723L, -5757034887131305500L, -2584607590486743971L, -8532908771695296838L, -6054449946191733143L, -2956376414312278525L, -8765264286586255934L, -6344894339805432014L, -3319431906329402113L, -8992173969096958177L, -6628531442943809817L, -3673978285252374367L, -9213765455923815836L, -6905520801477381891L, -4020214983419339459L, -413582710846786420L, -7176018221920323369L, -4358336758973016307L, -836234930288882479L, -7440175859071633406L, -4688533805412153853L, -1248981238337804412L, -7698142301602209614L, -5010991858575374113L, -1652053804791829737L, -7950062655635975442L, -5325892301117581398L, -2045679357969588844L, -8196078626372074883L, -5633412264537705700L, -2430079312244744221L, -8436328597794046994L, -5933724728815170839L, -2805469892591575644L, -8670947710510816634L, -6226998619711132888L, -3172062256211528206L, -8900067937773286985L, -6513398903789220827L, -3530062611309138130L, -9123818159709293187L, -6793086681209228580L, -3879672333084147821L, -237904397927796872L, -7066219276345954901L, -4221088077005055722L, -664674077828931749L, -7332950326284164199L, -4554501889427817345L, -1081441343357383777L, -7593429867239446717L, -4880101315621920492L, -1488440626100012711L, -7847804418953589800L, -5198069505264599346L, -1885900863153361279L, -8096217067111932656L, -5508585315462527915L, -2274045625900771990L, -8338807543829064350L, -5811823411358942533L, -2653093245771290262L, -8575712306248138270L, -6107954364382784934L, -3023256937051093263L, -8807064613298015146L, -6397144748195131028L, -3384744916816525881L, -9032994600651410532L, -6679557232386875260L, -3737760522056206171L, -60514634142869810L, -6955350673980375487L, -4082502324048081455L, -491441886632713915L, -7224680206786528053L, -4419164240055772162L, -912269281642327298L, -7487697328667536418L, -4747935642407032618L, -1323233534581402868L, -7744549986754458649L, -5069001465015685407L, -1724565812842218855L, -7995382660667468640L, -5382542307406947896L, -2116491865831296966L, -8240336443785642460L, -5688734536304665171L, -2499232151953443560L, -8479549122611984081L, -5987750384837592197L, -2873001962619602342L, -8713155254278333320L, -6279758049420528746L, -3238011543348273028L, -8941286242233752499L, -6564921784364802720L, -3594466212028615495L, -9164070410158966541L, -6843401994271320272L, -3942566474411762436L, -316522074587315140L, -7115355324258153819L, -4282508136895304370L, -741449152691742558L, -7380934748073420955L, -4614482416664388289L, -1156417002403097458L, -7640289654143017767L, -4938676049251384305L, -1561659043136842477L, -7893565929601608404L, -5255271393574622601L, -1957403223540890347L, -8140906042354138323L, -5564446534515285000L, -2343872149716718346L, -8382449121214030822L, -5866375383090150624L, -2721283210435300376L, -8618331034163144591L, -6161227774276542835L, -3089848699418290639L, -8848684464777513506L, -6449169562544503978L, -3449775934753242068L, -9073638986861858149L, -6730362715149934782L, -3801267375510030573L, -139898200960150313L, -7004965403241175802L, -4144520735624081848L, -568964901102714406L, -7273132090830278360L, -4479729095110460046L, -987975350460687153L, -7535013621679011327L, -4807081008671376254L, -1397165242411832414L, -7790757304148477115L, -5126760611758208489L, -1796764746270372707L, -8040506994060064798L, -5438947724147693094L, -2186998636757228463L, -8284403175614349646L, -5743817951090549153L, -2568086420435798537L, -8522583040413455942L, -6041542782089432023L, -2940242459184402125L, -8755180564631333184L, -6332289687361778576L, -3303676090774835316L, -8982326584375353929L, -6616222212041804507L, -3658591746624867729L, -9204148869281624187L, -6893500068174642330L, -4005189066790915008L, -394800315061255856L, -7164279224554366766L, -4343663012265570553L, -817892746904575288L, -7428711994456441411L, -4674203974643163860L, -1231068949876566920L, -7686947121313936181L, -4996997883215032323L, -1634561335591402499L, -7939129862385708418L, -5312226309554747619L, -2028596868516046619L, -8185402070463610993L};
        g = new Object();
        h = new pq8("ResolutionAnchorProvider", b4);
        i = new u4u((byte) 4);
    }

    public static final y830 A(Context context, kt5 kt5Var) {
        yut yutVarB;
        context.getClass();
        i930 i930Var = new i930(kt5Var.b);
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        imv imvVar = i930Var.a;
        imvVar.getClass();
        zgx zgxVar = kt5Var.c;
        if (context.getResources().getBoolean(R.bool.workmanager_test_configuration)) {
            yutVarB = new yut(applicationContext, WorkDatabase.class, null);
            yutVarB.i = true;
        } else {
            yutVarB = bb20.B(applicationContext, WorkDatabase.class, "androidx.work.workdb");
            yutVarB.h = new o6s(applicationContext, (byte) 21);
        }
        yutVarB.f = imvVar;
        yutVarB.d.add(new ko4());
        yutVarB.a(t3l.h);
        yutVarB.a(new a8t(applicationContext, 2, 3));
        yutVarB.a(t3l.i);
        yutVarB.a(t3l.j);
        yutVarB.a(new a8t(applicationContext, 5, 6));
        yutVarB.a(t3l.k);
        yutVarB.a(t3l.l);
        yutVarB.a(t3l.m);
        yutVarB.a(new a8t(applicationContext));
        yutVarB.a(new a8t(applicationContext, 10, 11));
        yutVarB.a(t3l.d);
        yutVarB.a(t3l.e);
        yutVarB.a(t3l.f);
        yutVarB.a(t3l.g);
        yutVarB.o = false;
        yutVarB.p = true;
        WorkDatabase workDatabase = (WorkDatabase) yutVarB.b();
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        bfz bfzVar = new bfz(applicationContext2, i930Var);
        wbr wbrVar = new wbr(context.getApplicationContext(), kt5Var, i930Var, workDatabase);
        return new y830(context.getApplicationContext(), kt5Var, i930Var, workDatabase, (List) z830.b.n(context, kt5Var, i930Var, workDatabase, bfzVar, wbrVar), wbrVar, bfzVar);
    }

    public static final File B(Context context, String str) {
        context.getClass();
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(str));
    }

    public static long C(int i2, int i3, int i4, int i5) {
        int i6 = 262142;
        int iMin = Math.min(i4, 262142);
        int iMin2 = i5 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i5, 262142);
        int i7 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i7 >= 8191) {
            if (i7 < 32767) {
                i6 = 65534;
            } else if (i7 < 65535) {
                i6 = 32766;
            } else {
                if (i7 >= 262143) {
                    e96.l(i7);
                    lr6.f();
                    return 0L;
                }
                i6 = 8190;
            }
        }
        return e96.a(Math.min(i6, i2), i3 != Integer.MAX_VALUE ? Math.min(i6, i3) : Integer.MAX_VALUE, iMin, iMin2);
    }

    public static long D(int i2, int i3, int i4, int i5) {
        int i6 = 262142;
        int iMin = Math.min(i2, 262142);
        int iMin2 = i3 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i3, 262142);
        int i7 = iMin2 == Integer.MAX_VALUE ? iMin : iMin2;
        if (i7 >= 8191) {
            if (i7 < 32767) {
                i6 = 65534;
            } else if (i7 < 65535) {
                i6 = 32766;
            } else {
                if (i7 >= 262143) {
                    e96.l(i7);
                    lr6.f();
                    return 0L;
                }
                i6 = 8190;
            }
        }
        return e96.a(iMin, iMin2, Math.min(i6, i4), i5 != Integer.MAX_VALUE ? Math.min(i6, i5) : Integer.MAX_VALUE);
    }

    public static final String E(long j, Resources resources) {
        resources.getClass();
        long j2 = j / 3600;
        String string = resources.getString(R.string.content_card_estimate_hours, String.valueOf(j2));
        string.getClass();
        String string2 = resources.getString(R.string.content_card_estimate_minutes, String.valueOf((j % 3600) / 60));
        string2.getClass();
        if (j == 0) {
            return "";
        }
        return j2 > 0 ? d6e.o(string, ServerSentEventKt.SPACE, string2) : string2;
    }

    public static final Object F(znk znkVar) {
        Object objR = znkVar.r();
        muh muhVar = objR instanceof muh ? (muh) objR : null;
        if (muhVar != null) {
            return muhVar.d0();
        }
        return null;
    }

    public static final mr4 G(bl20 bl20Var) {
        mr4 mr4VarZ;
        bl20Var.getClass();
        synchronized (i) {
            mr4VarZ = (mr4) bl20Var.b.d("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (mr4VarZ == null) {
                mr4VarZ = u8o.z();
                bl20Var.b.a("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", mr4VarZ);
            }
        }
        return mr4VarZ;
    }

    public static final void H(suh suhVar) {
        ln1.y0(suhVar).F();
    }

    public static boolean I(int i2) {
        if (i2 == 0) {
            return false;
        }
        ThreadLocal threadLocal = r05.a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int iRed = Color.red(i2);
        int iGreen = Color.green(i2);
        int iBlue = Color.blue(i2);
        if (dArr.length != 3) {
            k530.l("outXyz must have a length of 3.");
            return false;
        }
        double d2 = ((double) iRed) / 255.0d;
        double dPow = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = ((double) iGreen) / 255.0d;
        double dPow2 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        double d4 = ((double) iBlue) / 255.0d;
        double dPow3 = d4 < 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        double d5 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[1] = d5;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
        return d5 / 100.0d > 0.5d;
    }

    public static final boolean J(long j, ssq ssqVar) {
        long j2 = ssqVar.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L));
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        return (fIntBitsToFloat2 < 0.0f) | (fIntBitsToFloat > ((float) i2)) | (fIntBitsToFloat < 0.0f) | (fIntBitsToFloat2 > ((float) i3));
    }

    public static final boolean K(ssq ssqVar, long j, long j2) {
        int i2 = ssqVar.i == 1 ? 1 : 0;
        long j3 = ssqVar.c;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j3 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j3 & 4294967295L));
        float f2 = i2;
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (j2 >> 32)) * f2;
        float f3 = ((int) (j >> 32)) + fIntBitsToFloat3;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (j2 & 4294967295L)) * f2;
        return (fIntBitsToFloat > f3) | (fIntBitsToFloat < (-fIntBitsToFloat3)) | (fIntBitsToFloat2 < (-fIntBitsToFloat4)) | (fIntBitsToFloat2 > ((int) (j & 4294967295L)) + fIntBitsToFloat4);
    }

    public static int L(int i2, float f2, int i3) {
        return r05.b(r05.d(i3, Math.round(Color.alpha(i3) * f2)), i2);
    }

    /* JADX WARN: Code duplicated, block: B:135:0x020e  */
    public static final long M(int i2, int i3, String str) {
        char cCharAt;
        int i4;
        long j;
        char c2;
        char c3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        long j2;
        char c4;
        int i10;
        int i11;
        int i12;
        long j3 = 4294967295L;
        if (i2 == i3) {
            return (((long) i2) << 32) | (((long) Float.floatToRawIntBits(Float.NaN)) & 4294967295L);
        }
        char cCharAt2 = str.charAt(i2);
        boolean z = cCharAt2 == '-';
        if (z) {
            i4 = i2 + 1;
            if (i4 == i3) {
                return (((long) i4) << 32) | (((long) Float.floatToRawIntBits(Float.NaN)) & 4294967295L);
            }
            cCharAt = str.charAt(i4);
            if (((char) (cCharAt - '0')) >= '\n' && cCharAt != '.') {
                return (((long) i4) << 32) | (((long) Float.floatToRawIntBits(Float.NaN)) & 4294967295L);
            }
        } else {
            cCharAt = cCharAt2;
            i4 = i2;
        }
        int length = str.length();
        int i13 = i4;
        long j4 = 0;
        while (true) {
            if (i13 == i3) {
                j = j3;
                break;
            }
            j = j3;
            int i14 = cCharAt - '0';
            if (((char) i14) >= '\n') {
                break;
            }
            j4 = (j4 * 10) + ((long) i14);
            i13++;
            cCharAt = i13 < length ? str.charAt(i13) : (char) 0;
            j3 = j;
        }
        int i15 = i13 - i4;
        char c5 = '0';
        if (i13 == i3 || cCharAt != '.') {
            c2 = ' ';
            c3 = 1;
            i5 = i13;
            i6 = i5;
            i7 = 0;
        } else {
            int i16 = i13 + 1;
            c2 = ' ';
            i5 = i16;
            while (true) {
                c3 = 1;
                if (i3 - i5 < 4) {
                    i12 = i16;
                    break;
                }
                i12 = i16;
                long jCharAt = ((long) str.charAt(i5)) | (((long) str.charAt(i5 + 1)) << 16) | (((long) str.charAt(i5 + 2)) << 32) | (((long) str.charAt(i5 + 3)) << 48);
                long j5 = jCharAt - 13511005043687472L;
                int i17 = (((jCharAt + 19703549022044230L) | j5) & (-35747867511423104L)) != 0 ? -1 : (int) ((j5 * 281475406208040961L) >>> 48);
                if (i17 < 0) {
                    break;
                }
                j4 = (j4 * 10000) + ((long) i17);
                i5 += 4;
                i16 = i12;
            }
            char cCharAt3 = i5 < length ? str.charAt(i5) : (char) 0;
            loop2: while (true) {
                cCharAt = cCharAt3;
                while (true) {
                    if (i5 == i3) {
                        break loop2;
                    }
                    int i18 = cCharAt - '0';
                    if (((char) i18) >= '\n') {
                        break loop2;
                    }
                    j4 = (j4 * 10) + ((long) i18);
                    i5++;
                    if (i5 < length) {
                        break;
                    }
                    cCharAt = 0;
                }
                cCharAt3 = str.charAt(i5);
            }
            i7 = i12 - i5;
            i15 -= i7;
            i6 = i12;
        }
        if (i15 == 0) {
            return (((long) i5) << c2) | (((long) Float.floatToRawIntBits(Float.NaN)) & j);
        }
        if ((cCharAt | ' ') == 101) {
            i8 = i5 + 1;
            char cCharAt4 = i8 < length ? str.charAt(i8) : (char) 0;
            char c6 = cCharAt4 == '-' ? c3 : (char) 0;
            if (c6 != 0 || cCharAt4 == '+') {
                i8 = i5 + 2;
            }
            char cCharAt5 = str.charAt(i8);
            i9 = 0;
            while (true) {
                if (i8 == i3) {
                    i11 = i7;
                    break;
                }
                int i19 = cCharAt5 - c5;
                i11 = i7;
                if (((char) i19) >= '\n') {
                    break;
                }
                if (i9 < 1024) {
                    i9 = (i9 * 10) + i19;
                }
                i8++;
                cCharAt5 = i8 < length ? str.charAt(i8) : (char) 0;
                i7 = i11;
                c5 = '0';
            }
            if (c6 != 0) {
                i9 = -i9;
            }
            i7 = i11 + i9;
        } else {
            i8 = i5;
            i9 = 0;
        }
        int i20 = 19;
        if (i15 > 19) {
            char cCharAt6 = str.charAt(i4);
            int i21 = i4;
            while (true) {
                if (i8 == i3) {
                    i10 = i20;
                    break;
                }
                if (cCharAt6 != '0' && cCharAt6 != '.') {
                    i10 = 19;
                    break;
                }
                if (cCharAt6 == '0') {
                    i15--;
                }
                i21++;
                cCharAt6 = i21 < length ? str.charAt(i21) : (char) 0;
                i20 = 19;
            }
            if (i15 > i10) {
                char cCharAt7 = str.charAt(i4);
                j2 = 0;
                while (i4 != i13) {
                    k610 k610Var = l610.c;
                    if (Long.compareUnsigned(j2, 1000000000000000000L) >= 0) {
                        break;
                    }
                    j2 = (j2 * 10) + ((long) (cCharAt7 - '0'));
                    i4++;
                    cCharAt7 = i4 < length ? str.charAt(i4) : (char) 0;
                }
                k610 k610Var2 = l610.c;
                if (Long.compareUnsigned(j2, 1000000000000000000L) >= 0) {
                    i7 = (i13 - i4) + i9;
                } else {
                    char cCharAt8 = str.charAt(i6);
                    int i22 = i6;
                    while (i22 != i5 && Long.compareUnsigned(j2, 1000000000000000000L) < 0) {
                        j2 = (j2 * 10) + ((long) (cCharAt8 - '0'));
                        i22++;
                        cCharAt8 = i22 < length ? str.charAt(i22) : (char) 0;
                    }
                    i7 = (i6 - i22) + i9;
                }
                c4 = c3;
            } else {
                j2 = j4;
                c4 = 0;
            }
        } else {
            j2 = j4;
            c4 = 0;
        }
        if (-10 <= i7 && i7 < 11 && c4 == 0) {
            k610 k610Var3 = l610.c;
            if (Long.compareUnsigned(j2, 16777216L) <= 0) {
                float f2 = j2;
                float[] fArr = e;
                float f3 = i7 < 0 ? f2 / fArr[-i7] : f2 * fArr[i7];
                if (z) {
                    f3 = -f3;
                }
                return (((long) i8) << c2) | (((long) Float.floatToRawIntBits(f3)) & j);
            }
        }
        if (j2 == 0) {
            return (((long) i8) << c2) | (((long) Float.floatToRawIntBits(z != 0 ? -0.0f : 0.0f)) & j);
        }
        if (-126 > i7 || i7 >= 128) {
            return (((long) i8) << c2) | (((long) Float.floatToRawIntBits(Float.parseFloat(str.substring(i2, i8)))) & j);
        }
        long j6 = f[i7 + 325];
        k610 k610Var4 = l610.c;
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j2);
        long j7 = j2 << iNumberOfLeadingZeros;
        long j8 = j7 & j;
        long j9 = j7 >>> c2;
        long j10 = j6 & j;
        long j11 = j6 >>> c2;
        long j12 = j9 * j11;
        long j13 = j11 * j8;
        long j14 = j12 + ((((j9 * j10) + ((j8 * j10) >>> c2)) + (j13 & j)) >>> c2) + (j13 >>> c2);
        int i23 = (int) (j14 >>> 63);
        long j15 = j14 >>> (i23 + 9);
        int i24 = iNumberOfLeadingZeros + (i23 ^ 1);
        long j16 = j14 & 511;
        if (j16 == 511 || (j16 == 0 && (3 & j15) == 1)) {
            return (((long) i8) << c2) | (((long) Float.floatToRawIntBits(Float.parseFloat(str.substring(i2, i8)))) & j);
        }
        long j17 = (j15 + 1) >>> c3;
        if (j17 >= 9007199254740992L) {
            i24--;
            j17 = 4503599627370496L;
        }
        long j18 = j17 & (-4503599627370497L);
        long j19 = (((((long) i7) * 217706) >> 16) + 1087) - ((long) i24);
        if (j19 < 1 || j19 > 2046) {
            return (((long) i8) << c2) | (((long) Float.floatToRawIntBits(Float.parseFloat(str.substring(i2, i8)))) & j);
        }
        return (((long) i8) << c2) | (((long) Float.floatToRawIntBits((float) Double.longBitsToDouble((j19 << 52) | j18 | (z != 0 ? Long.MIN_VALUE : 0L)))) & j);
    }

    public static final long N(ssq ssqVar, boolean z) {
        long jH = z1o.h(ssqVar.c, ssqVar.g);
        if (z || !ssqVar.b()) {
            return jH;
        }
        return 0L;
    }

    public static final void O(int i2, int i3, Object[] objArr) {
        objArr.getClass();
        while (i2 < i3) {
            objArr[i2] = null;
            i2++;
        }
    }

    public static final o7l P(o7l o7lVar, float f2) {
        return f2 == 0.0f ? o7lVar : ln1.b0(o7lVar, 0.0f, 0.0f, 0.0f, f2, 0L, null, 524031);
    }

    public static void Q(EditorInfo editorInfo, CharSequence charSequence) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            p0n.i(editorInfo, charSequence);
            return;
        }
        charSequence.getClass();
        if (i2 >= 30) {
            p0n.i(editorInfo, charSequence);
            return;
        }
        int i3 = editorInfo.initialSelStart;
        int i4 = editorInfo.initialSelEnd;
        int i5 = i3 > i4 ? i4 : i3;
        if (i3 <= i4) {
            i3 = i4;
        }
        int length = charSequence.length();
        if (i5 < 0 || i3 > length) {
            R(editorInfo, null, 0, 0);
            return;
        }
        int i6 = editorInfo.inputType & 4095;
        if (i6 == 129 || i6 == 225 || i6 == 18) {
            R(editorInfo, null, 0, 0);
            return;
        }
        if (length <= 2048) {
            R(editorInfo, charSequence, i5, i3);
            return;
        }
        int i7 = i3 - i5;
        int i8 = i7 > 1024 ? 0 : i7;
        int i9 = 2048 - i8;
        int iMin = Math.min(charSequence.length() - i3, i9 - Math.min(i5, (int) (((double) i9) * 0.8d)));
        int iMin2 = Math.min(i5, i9 - iMin);
        int i10 = i5 - iMin2;
        if (Character.isLowSurrogate(charSequence.charAt(i10))) {
            i10++;
            iMin2--;
        }
        if (Character.isHighSurrogate(charSequence.charAt((i3 + iMin) - 1))) {
            iMin--;
        }
        int i11 = iMin2 + i8;
        R(editorInfo, i8 != i7 ? TextUtils.concat(charSequence.subSequence(i10, i10 + iMin2), charSequence.subSequence(i3, iMin + i3)) : charSequence.subSequence(i10, i11 + iMin + i10), iMin2, i11);
    }

    public static void R(EditorInfo editorInfo, CharSequence charSequence, int i2, int i3) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", i2);
        editorInfo.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", i3);
    }

    public static final String S(Object[] objArr, int i2, int i3, w4 w4Var) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2 + i4];
            if (obj == w4Var) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static final jrj T(jrj jrjVar, int i2) {
        u7k u7kVar = jrjVar.i;
        return jrj.a(jrjVar, null, null, null, null, null, null, null, null, u7kVar != null ? u7k.a(u7kVar, 0, i2, 7) : new u7k(0, 0, 0, i2), null, null, null, false, false, false, false, false, 524031);
    }

    public static final jrj U(jrj jrjVar, int i2) {
        u7k u7kVar = jrjVar.i;
        return jrj.a(jrjVar, null, null, null, null, null, null, null, null, u7kVar != null ? u7k.a(u7kVar, i2, 0, 13) : new u7k(0, i2, 0, 0), null, null, null, false, false, false, false, false, 524031);
    }

    public static wc3 b(l61 l61Var, int i2) {
        wc3 wc3Var = new wc3(l61Var, (((long) l61Var.a.getHeight()) & 4294967295L) | (((long) l61Var.a.getWidth()) << 32));
        wc3Var.h = i2;
        return wc3Var;
    }

    public static final void c(uly ulyVar, String str, Function2 function2, np20 np20Var, Function2 function3, Function2 function4, boolean z, boolean z2, boolean z3, lgl lglVar, aso asoVar, rwv rwvVar, mr8 mr8Var, Function2 function5, rk5 rk5Var, int i2, int i3) {
        int i4;
        Function2 function6;
        Function2 function7;
        Function2 function8;
        int i5;
        wce wceVar;
        rng rngVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(418608794);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.f(ulyVar.ordinal()) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.h(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            function6 = function2;
            i4 |= wceVar2.j(function6) ? 256 : 128;
        } else {
            function6 = function2;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar2.h(np20Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= wceVar2.j(null) ? 16384 : 8192;
        }
        int i6 = i2 & 196608;
        int i7 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        if (i6 == 0) {
            function7 = function3;
            i4 |= wceVar2.j(function7) ? 131072 : 65536;
        } else {
            function7 = function3;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= wceVar2.j(null) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i2) == 0) {
            function8 = function4;
            i4 |= wceVar2.j(function8) ? 8388608 : 4194304;
        } else {
            function8 = function4;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= wceVar2.i(z) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= wceVar2.i(z2) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (wceVar2.i(z3) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= wceVar2.h(lglVar) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= wceVar2.h(asoVar) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= wceVar2.h(rwvVar) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= wceVar2.h(mr8Var) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            if (wceVar2.j(function5)) {
                i7 = 131072;
            }
            i5 |= i7;
        }
        if (wceVar2.t0(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 74899) == 74898) ? false : true)) {
            boolean z4 = ((i4 & SyslogConstants.LOG_ALERT) == 32) | ((i4 & 7168) == 2048);
            Object objO0 = wceVar2.o0();
            if (z4 || objO0 == qk5.a) {
                objO0 = np20Var.a(new vf1(str));
                wceVar2.R0(objO0);
            }
            String str2 = ((uo00) objO0).a.c;
            if (((Boolean) jq6.t(lglVar, wceVar2, (i5 >> 3) & 14).getValue()).booleanValue()) {
                rngVar = rng.Focused;
            } else {
                rngVar = str2.length() == 0 ? rng.UnfocusedEmpty : rng.UnfocusedNotEmpty;
            }
            rky rkyVar = new rky(mr8Var, z2, z3, lglVar);
            bx9 bx9Var = r510.b;
            q510 q510Var = (q510) wceVar2.n(bx9Var);
            ioy ioyVar = q510Var.g;
            ioy ioyVar2 = q510Var.l;
            long jB = ioyVar.b();
            long j = vz4.j;
            boolean z5 = (l610.a(jB, j) && !l610.a(ioyVar2.b(), j)) || (!l610.a(ioyVar.b(), j) && l610.a(ioyVar2.b(), j));
            hct hctVar = hct.s;
            wceVar2.F0(-1443813555);
            long jB2 = ((q510) wceVar2.n(bx9Var)).l.b();
            if (z5) {
                wceVar2.F0(-887928539);
                if (jB2 == 16) {
                    jB2 = ((vz4) rkyVar.invoke(rngVar, wceVar2, 0)).a;
                }
                wceVar2.C();
            } else {
                wceVar2.F0(1218284988);
                wceVar2.C();
            }
            long j2 = jB2;
            wceVar2.C();
            wceVar2.F0(-1443806289);
            long jB3 = ((q510) wceVar2.n(bx9Var)).g.b();
            if (z5) {
                wceVar2.F0(-1026713946);
                if (jB3 == 16) {
                    jB3 = ((vz4) rkyVar.invoke(rngVar, wceVar2, 0)).a;
                }
                wceVar2.C();
            } else {
                wceVar2.F0(798166043);
                wceVar2.C();
            }
            long j3 = jB3;
            wceVar2.C();
            wceVar = wceVar2;
            hctVar.h(rngVar, j2, j3, rkyVar, false, szr.K(33336375, wceVar, new qky(function7, str2, mr8Var, z2, z3, lglVar, function8, rwvVar, ulyVar, function6, z, asoVar, z5, function5)), wceVar, 1769472);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new c97(ulyVar, str, function2, np20Var, function3, function4, z, z2, z3, lglVar, asoVar, rwvVar, mr8Var, function5, i2, i3);
        }
    }

    public static final void d(final long j, ioy ioyVar, final Function2 function2, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2064632657);
        int i5 = (wceVar.g(j) ? 4 : 2) | i2;
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
        } else {
            i4 = i5 | (wceVar.h(ioyVar) ? 32 : 16);
        }
        final Float f2 = null;
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= wceVar.h(null) ? 256 : 128;
        }
        int i7 = i4 | (wceVar.j(function2) ? 2048 : 1024);
        if (wceVar.t0(i7 & 1, (i7 & 1171) != 1170)) {
            if (i6 != 0) {
                ioyVar = null;
            }
            gh5 gh5VarK = szr.K(-650790565, wceVar, new Function2() { // from class: kky
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    rk5 rk5Var2 = (rk5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                        bx9 bx9Var = wa6.a;
                        long j2 = j;
                        isg.b(bx9Var.a(new vz4(j2)), szr.K(-1624601445, wceVar2, new d51(j2, f2, function2)), wceVar2, 56);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            });
            if (ioyVar != null) {
                wceVar.F0(-162880673);
                wmy.a(ioyVar, gh5VarK, wceVar, ((i7 >> 3) & 14) | 48);
            } else {
                wceVar.F0(-162879037);
                gh5VarK.invoke(wceVar, 6);
            }
            wceVar.C();
        } else {
            wceVar.w0();
        }
        final ioy ioyVar2 = ioyVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: lky
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    a930.d(j, ioyVar2, function2, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void f(nml nmlVar, eju ejuVar, gh5 gh5Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(233973821);
        if ((((wceVar.j(nmlVar) ? 4 : 2) | i2 | (wceVar.j(ejuVar) ? 32 : 16)) & 147) == 146 && wceVar.W()) {
            wceVar.w0();
        } else {
            isg.c(new cor[]{r7j.a.a(nmlVar), s5j.a().a(nmlVar), n7j.a().a(nmlVar)}, szr.K(1808964477, wceVar, new pml(ejuVar, gh5Var)), wceVar, 56);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new oq3(nmlVar, ejuVar, gh5Var, i2, (byte) 2);
        }
    }

    public static final void h(eju ejuVar, gh5 gh5Var, rk5 rk5Var, int i2) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(832919318);
        byte b2 = 4;
        int i3 = (wceVar.j(ejuVar) ? 4 : 2) | i2 | (wceVar.j(gh5Var) ? 32 : 16);
        byte b3 = 18;
        if ((i3 & 19) == 18 && wceVar.W()) {
            wceVar.w0();
        } else {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = new j0b(b3);
                wceVar.R0(objO0);
            }
            Function1 function1 = (Function1) objO0;
            ol20 ol20VarA = r7j.a(wceVar);
            if (ol20VarA == null) {
                k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            uos uosVar = tos.a;
            ceh cehVarB = uosVar.b(cy2.class);
            swf swfVar = new swf((byte) 1);
            swfVar.w(uosVar.b(cy2.class), function1);
            cy2 cy2Var = (cy2) s9j.U(cehVarB, ol20VarA, null, swfVar.x(), ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b, wceVar);
            cy2Var.d = new vwh(ejuVar);
            ejuVar.b(cy2Var.c, gh5Var, wceVar, ((i3 << 6) & 896) | (i3 & SyslogConstants.LOG_ALERT));
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jd9(ejuVar, gh5Var, i2, b2);
        }
    }

    public static final void i(boolean z, Function0 function0, rk5 rk5Var, int i2) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(148262536);
        int i3 = (wceVar.i(z) ? 4 : 2) | i2 | (wceVar.j(function0) ? 32 : 16);
        byte b2 = 1;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            int iB = gmk.b(((j39) wceVar.n(lm5.h)).x0(24.0f));
            ipa ipaVarF = bpa.f(uq50.o0(450, 50, null, 4), 2);
            j210 j210VarO0 = uq50.o0(200, 0, null, 6);
            boolean zF = wceVar.f(iB);
            Object objO0 = wceVar.o0();
            if (zF || objO0 == qk5.a) {
                objO0 = new g4v(iB);
                wceVar.R0(objO0);
            }
            ipa ipaVarA = ipaVarF.a(bpa.o(j210VarO0, (Function1) objO0));
            w1b w1bVarG = bpa.g(uq50.o0(50, 0, null, 6), 2);
            o7l o7lVarM = ga20.m(phw.r(l7l.b, 48.0f), 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.N());
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVarM);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            j740.g(z, null, ipaVarA, w1bVarG, null, uq50.a, wceVar, (i3 & 14) | 199680, 18);
            j740.g(!z, null, ipaVarA, w1bVarG, null, szr.K(-131988387, wceVar, new bq4(function0, b2)), wceVar, 199680, 18);
            wceVar.z();
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cn6(z, function0, i2);
        }
    }

    public static final void j(int i2, gh5 gh5Var, rk5 rk5Var, o7l o7lVar) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1854833411);
        int i3 = (wceVar.h(o7lVar) ? 4 : 2) | i2;
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = qj3.g;
                wceVar.R0(objO0);
            }
            mok mokVar = (mok) objO0;
            int iHashCode = Long.hashCode(wceVar.N());
            q2q q2qVarP = wceVar.P();
            o7l o7lVarF = e78.F(wceVar, o7lVar);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.U()) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVar, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            gh5Var.invoke(wceVar, 6);
            wceVar.z();
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jd9(o7lVar, gh5Var, i2, (byte) 5);
        }
    }

    public static final o7l k(o7l o7lVar, float f2) {
        return f2 == 1.0f ? o7lVar : ln1.b0(o7lVar, 0.0f, 0.0f, f2, 0.0f, 0L, null, 520187);
    }

    public static final rkj m(elj eljVar, boolean z, clj cljVar, int i2, rk5 rk5Var, int i3) {
        wce wceVar = (wce) rk5Var;
        wceVar.G0(683659508);
        boolean z2 = (i3 & 2) != 0 ? true : z;
        clj cljVar2 = (i3 & 16) != 0 ? null : cljVar;
        int i4 = (i3 & 64) != 0 ? 1 : i2;
        blj bljVar = blj.Immediately;
        if (i4 <= 0) {
            wg3.l(d6e.h(i4, "Iterations must be a positive number (", ")."));
            return null;
        }
        if (Float.isInfinite(1.0f) || Float.isNaN(1.0f)) {
            wg3.l("Speed must be a finite number. It is 1.0.");
            return null;
        }
        rkj rkjVarW = jq6.W(wceVar);
        wceVar.G0(-180606964);
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            objO0 = b.d(Boolean.valueOf(z2), vlf.t);
            wceVar.R0(objO0);
        }
        uhl uhlVar = (uhl) objO0;
        wceVar.D();
        wceVar.G0(-180606834);
        Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
        Matrix matrix = ib20.a;
        float f2 = 1.0f / Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        wceVar.D();
        isg.n(new Object[]{eljVar, Boolean.valueOf(z2), cljVar2, Float.valueOf(f2), Integer.valueOf(i4)}, new wb1(z2, true, rkjVarW, eljVar, i4, false, f2, cljVar2, bljVar, uhlVar, null), wceVar);
        wceVar.D();
        return rkjVarW;
    }

    public static final int n(int i2, cil cilVar) {
        int i3 = cilVar.d - 1;
        int i4 = 0;
        while (i4 < i3) {
            int i5 = ((i3 - i4) / 2) + i4;
            Object[] objArr = cilVar.b;
            int i6 = ((wyg) objArr[i5]).a;
            if (i6 != i2) {
                if (i6 < i2) {
                    i4 = i5 + 1;
                    if (i2 < ((wyg) objArr[i4]).a) {
                    }
                } else {
                    i3 = i5 - 1;
                }
            }
            return i5;
        }
        return i4;
    }

    public static final o7l o(o7l o7lVar) {
        o7lVar.getClass();
        return owx.a(o7lVar, Unit.a, hnf.b);
    }

    public static final nw3 p(Function2 function2) {
        return new nw3(function2, h.b, -2, im3.SUSPEND);
    }

    public static final jrj q(y3e y3eVar, jrj jrjVar, erj[] erjVarArr, ofy ofyVar) {
        for (erj erjVar : erjVarArr) {
            jrjVar = (jrj) y3eVar.invoke(jrjVar, erjVar, ofyVar);
        }
        return jrjVar;
    }

    public static final boolean r(ssq ssqVar) {
        return (ssqVar.b() || ssqVar.h || !ssqVar.d) ? false : true;
    }

    public static final boolean s(ssq ssqVar) {
        return !ssqVar.h && ssqVar.d;
    }

    public static final boolean t(ssq ssqVar) {
        return (ssqVar.b() || !ssqVar.h || ssqVar.d) ? false : true;
    }

    public static final boolean u(ssq ssqVar) {
        return ssqVar.h && !ssqVar.d;
    }

    public static o7l v(o7l o7lVar, String str, Function0 function0, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        o7lVar.getClass();
        function0.getClass();
        return e78.p(o7lVar, new gnf(str, function0, (byte) 0));
    }

    public static final List w(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return y9a.b;
        }
        if (size == 1) {
            return a.c(CollectionsKt.U(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    public static int x(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[ByteChannelKt.CHANNEL_MAX_SIZE];
        int i2 = 0;
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 == -1) {
                return i2;
            }
            outputStream.write(bArr, 0, i3);
            i2 += i3;
        }
    }

    public static final jrj y(jrj jrjVar) {
        Double d2 = jrjVar.a;
        Double d3 = jrjVar.b;
        Double dValueOf = Double.valueOf(17.0d);
        Double dValueOf2 = Double.valueOf(0.0d);
        d44 d44Var = d44.a;
        return jrj.a(jrjVar, null, null, null, d2, d3, dValueOf, dValueOf2, dValueOf2, null, null, d44Var, d44Var, false, false, false, false, false, 520455);
    }

    public static final jrj z(jrj jrjVar) {
        Double d2 = jrjVar.c;
        Double d3 = jrjVar.a;
        Double d4 = jrjVar.b;
        double d5 = (jrjVar.o && jrjVar.q) ? 45.0d : 0.0d;
        Double dValueOf = Double.valueOf(17.0d);
        Double dValueOf2 = Double.valueOf(d5);
        e44 e44Var = e44.a;
        return jrj.a(jrjVar, null, null, null, d3, d4, dValueOf, d2, dValueOf2, null, null, e44Var, e44Var, false, false, false, false, false, 520455);
    }
}
