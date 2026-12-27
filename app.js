/* ================================================================
   MOODNOTE — Emotion-Adaptive Feelings Journal
   Every note detects emotion, saves its own unique visual theme,
   and suggests tailored actions & grounding micro-tools.
   ================================================================ */

const EMOTIONS = {
  neutral: {
    id: 'neutral',
    label: 'Listening',
    icon: '✦',
    vibe: 'Warm alabaster parchment',
    swatch: '#9c8b76',
    reflection: 'Start writing freely — I will listen to your words and shape this note’s theme around how you feel.',
    sub: 'Every note saves its own unique colors, background motif, and suggestions.',
    palette: {
      bg1: '#f5f2ec', bg2: '#eae3d6', bg3: '#f2ece2',
      ink: '#2c2823', muted: '#6b6258',
      surface: 'rgba(255, 255, 255, 0.56)',
      surfaceStrong: 'rgba(255, 255, 255, 0.80)',
      border: 'rgba(44, 40, 35, 0.12)',
      accent: '#7f6d5a',
      accentSoft: 'rgba(127, 109, 90, 0.12)',
      accentInk: '#ffffff',
      glow1: 'rgba(210, 190, 160, 0.38)',
      glow2: 'rgba(226, 212, 194, 0.36)',
      motifColor: '#6b6258',
      motifOpacity: '0.07',
      shadow: '0 18px 48px -24px rgba(24, 20, 16, 0.16)'
    },
    keywords: [],
    phrases: [],
    suggestions: [
      ['Take one honest sentence and write what is sitting heaviest on your mind.', 'Name one emotion word that feels closest right now, even if it is messy.', 'Notice your shoulders and jaw — soften them before you write more.', 'Don’t edit or judge yourself; write like no one else will read this.'],
      ['Describe what happened today in three simple lines without explaining it away.', 'Check in with your body: rested, tense, hungry, wired, or numb?', 'Write down one small thing you wish someone understood right now.', 'Leave space for what you don’t know yet.']
    ],
    toolType: 'prompt'
  },
  joy: {
    id: 'joy',
    label: 'Joyful',
    icon: '☀',
    vibe: 'Sunlit apricot daylight',
    swatch: '#e08b22',
    reflection: 'This reads bright and full of warmth. Hold onto this light for a moment.',
    sub: 'Savoring good feelings makes them easier to return to on harder days.',
    palette: {
      bg1: '#fff7e5', bg2: '#fde5b8', bg3: '#ffdfbf',
      ink: '#3a2815', muted: '#7d5b36',
      surface: 'rgba(255, 250, 240, 0.58)',
      surfaceStrong: 'rgba(255, 252, 245, 0.84)',
      border: 'rgba(130, 82, 24, 0.14)',
      accent: '#c76c0e',
      accentSoft: 'rgba(224, 139, 34, 0.16)',
      accentInk: '#ffffff',
      glow1: 'rgba(255, 205, 110, 0.52)',
      glow2: 'rgba(255, 175, 128, 0.42)',
      motifColor: '#c97416',
      motifOpacity: '0.10',
      shadow: '0 20px 50px -24px rgba(155, 88, 18, 0.22)'
    },
    keywords: ['happy','joy','joyful','excited','smile','smiling','laugh','laughed','laughing','amazing','wonderful','great','awesome','yay','celebrate','celebrating','love','loved','bright','sunny','thrilled','delighted','fun','blessed','cheerful','glad','ecstatic','best','elated','proud'],
    phrases: ['best day','so happy','feeling great','cant stop smiling',"can't stop smiling",'made my day','over the moon','good news','in a great mood','really happy','feeling good','so good'],
    suggestions: [
      ['Write down the exact detail that made you smile so you remember it later.', 'Share this small win with one friend who will genuinely celebrate with you.', 'Take a mental snapshot: notice what you see, hear, and feel right now.', 'Turn this momentum into one kind gesture for your future self.'],
      ['Bookmark this note — it will be gold on a rainy afternoon.', 'Put on a song that matches this energy for three minutes.', 'Write one thing you did to help create this good moment.', 'Carry this lightness into your next conversation today.']
    ],
    toolType: 'spark'
  },
  calm: {
    id: 'calm',
    label: 'Calm',
    icon: '◌',
    vibe: 'Coastal sage & still water',
    swatch: '#3a8478',
    reflection: 'There is a quiet steadiness in your words. Let yourself stay here a while.',
    sub: 'Peace is worth protecting — move slowly if you can.',
    palette: {
      bg1: '#e6f1ed', bg2: '#cfe4de', bg3: '#e7f0f3',
      ink: '#1d322d', muted: '#4c6d65',
      surface: 'rgba(245, 251, 249, 0.56)',
      surfaceStrong: 'rgba(248, 253, 251, 0.82)',
      border: 'rgba(29, 50, 45, 0.12)',
      accent: '#2c6e63',
      accentSoft: 'rgba(44, 110, 99, 0.13)',
      accentInk: '#ffffff',
      glow1: 'rgba(130, 196, 184, 0.42)',
      glow2: 'rgba(165, 206, 224, 0.36)',
      motifColor: '#2f6f65',
      motifOpacity: '0.10',
      shadow: '0 20px 50px -24px rgba(24, 62, 54, 0.18)'
    },
    keywords: ['calm','peace','peaceful','quiet','serene','still','relaxed','relax','gentle','soft','breathe','breathing','slow','steady','balanced','grounded','rested','tranquil','content','easy','ease','cozy','clear','light','settled','okay','fine','mindful','present'],
    phrases: ['at peace','deep breath','feeling calm','quiet morning','slow down','feels good to rest','taking it easy','clear head','nothing rushed'],
    suggestions: [
      ['Keep your next 30 minutes unhurried — skip unnecessary notifications.', 'Make a warm drink and enjoy the first five sips without a screen.', 'Note what helped you reach this steady state so you can repeat it.', 'Stretch your neck and shoulders slowly to anchor this calm in your body.'],
      ['Step near a window and look at the farthest thing you can see.', 'Let one task wait until tomorrow without guilt.', 'Close your eyes for sixty seconds and just listen to the room.', 'Carry this slow pace into the rest of your evening.']
    ],
    toolType: 'stillness'
  },
  grateful: {
    id: 'grateful',
    label: 'Grateful',
    icon: '❀',
    vibe: 'Honey blush & warm linen',
    swatch: '#c06256',
    reflection: 'Your words feel tender and appreciative. Noticing what is good softens everything.',
    sub: 'Gratitude works best when it is specific and small.',
    palette: {
      bg1: '#fcf1ec', bg2: '#f4d7cb', bg3: '#fae7d7',
      ink: '#3c2420', muted: '#7d534b',
      surface: 'rgba(255, 248, 245, 0.58)',
      surfaceStrong: 'rgba(255, 250, 248, 0.84)',
      border: 'rgba(125, 65, 55, 0.13)',
      accent: '#b05146',
      accentSoft: 'rgba(176, 81, 70, 0.13)',
      accentInk: '#ffffff',
      glow1: 'rgba(244, 180, 162, 0.48)',
      glow2: 'rgba(248, 206, 168, 0.42)',
      motifColor: '#b05146',
      motifOpacity: '0.09',
      shadow: '0 20px 50px -24px rgba(120, 48, 38, 0.18)'
    },
    keywords: ['grateful','thankful','thanks','thank','appreciate','appreciative','gratitude','blessing','lucky','fortunate','kindness','kind','warm','heart','cherish','support','supported','sweet','tender','family','friend','friends','home','comfort','comforting','care','caring','hug'],
    phrases: ['thankful for','grateful for','means a lot','so lucky','appreciate them','warm heart','feel supported','glad to have'],
    suggestions: [
      ['Send a quick, honest “thank you” to one person who came to mind.', 'Write down one ordinary comfort you usually overlook.', 'Notice how gratitude feels physically — in your chest, face, or breathing.', 'Keep a tiny phrase from this note to revisit when things feel scarce.'],
      ['Appreciate one thing your own body or mind did for you today.', 'Let yourself receive kindness without rushing to repay it.', 'Take one slow breath and name three things in this room that serve you.', 'End the note with one wish for someone you care about.']
    ],
    toolType: 'spark'
  },
  inspired: {
    id: 'inspired',
    label: 'Inspired',
    icon: '✧',
    vibe: 'Crisp cerulean morning',
    swatch: '#2472b5',
    reflection: 'There is a spark of curiosity and forward energy here. Capture the shape of it before it fades.',
    sub: 'One tiny concrete step beats waiting for the perfect plan.',
    palette: {
      bg1: '#eaf4fc', bg2: '#cce3f6', bg3: '#e7f4ed',
      ink: '#162a3d', muted: '#42607a',
      surface: 'rgba(246, 251, 255, 0.56)',
      surfaceStrong: 'rgba(249, 253, 255, 0.84)',
      border: 'rgba(22, 42, 61, 0.12)',
      accent: '#1b64a6',
      accentSoft: 'rgba(27, 100, 166, 0.12)',
      accentInk: '#ffffff',
      glow1: 'rgba(130, 190, 244, 0.44)',
      glow2: 'rgba(155, 224, 196, 0.36)',
      motifColor: '#1b64a6',
      motifOpacity: '0.09',
      shadow: '0 20px 50px -24px rgba(18, 62, 105, 0.18)'
    },
    keywords: ['inspired','idea','ideas','creative','create','build','dream','dreaming','motivated','motivation','energy','energized','curious','wonder','possibility','future','goal','goals','plan','focus','spark','art','music','write','design','learn','ready','determined','hopeful','hope','ambitious'],
    phrases: ['new idea',"can't wait to",'cant wait to','feeling motivated','ready to start','want to build','fresh start','big dream','clear vision','figuring it out','excited to'],
    suggestions: [
      ['Shrink this idea into a 10-minute first step you can do today.', 'Write the rough version first — perfection slows momentum.', 'Put a time block on your calendar before the spark cools.', 'Sketch or list three words that describe the feeling you want to create.'],
      ['Share the seed of the idea with someone whose taste you trust.', 'Clear one distraction from your desk so you can begin cleanly.', 'Ask: what is the simplest version that already works?', 'Save any loose links or fragments right here in this note.']
    ],
    toolType: 'spark'
  },
  anxious: {
    id: 'anxious',
    label: 'Anxious',
    icon: '≈',
    vibe: 'Cool twilight mist',
    swatch: '#6fa9b8',
    reflection: 'It sounds like your mind is racing ahead to protect you. You do not have to solve everything this minute.',
    sub: 'Try slowing your exhale first — your thoughts will follow.',
    palette: {
      bg1: '#1a2430', bg2: '#223140', bg3: '#18222d',
      ink: '#e7eef5', muted: '#99aec2',
      surface: 'rgba(30, 43, 58, 0.62)',
      surfaceStrong: 'rgba(36, 51, 69, 0.84)',
      border: 'rgba(180, 210, 232, 0.14)',
      accent: '#78bac9',
      accentSoft: 'rgba(120, 186, 201, 0.16)',
      accentInk: '#12202a',
      glow1: 'rgba(92, 160, 178, 0.24)',
      glow2: 'rgba(84, 128, 168, 0.22)',
      motifColor: '#8ecae0',
      motifOpacity: '0.09',
      shadow: '0 22px 54px -24px rgba(0, 0, 0, 0.55)'
    },
    keywords: ['anxious','anxiety','worried','worry','nervous','scared','afraid','panic','panicking','overthinking','racing','tense','uneasy','restless','dread','uncertain','stress','stressed','butterflies','fear','spiraling','insomnia'],
    phrases: ['what if',"can't stop thinking",'cant stop thinking','so stressed','heart is racing',"mind won't stop",'feeling anxious','scared about','worried about','keep overthinking','on edge','tight chest','freaking out',"can't sleep"],
    suggestions: [
      ['Do 3 rounds of the guided breath below (long exhale signals safety).', 'Name 5 things you can see and 3 things you can physically touch.', 'Separate what you know for a fact from what your mind is predicting.', 'Drink a glass of cool water and unclench your hands.'],
      ['Write the worst-case worry in one line, then one realistic outcome.', 'Put your phone face down for 15 minutes to lower input noise.', 'Ask: what is the one tiny thing inside my control today?', 'If it still feels heavy tonight, tell yourself you can revisit it tomorrow.']
    ],
    toolType: 'breath'
  },
  sad: {
    id: 'sad',
    label: 'Sad',
    icon: '☂',
    vibe: 'Rainy dusk & slate blue',
    swatch: '#7b9ed4',
    reflection: 'This feels heavy and tender. You are allowed to feel sad without rushing to fix it.',
    sub: 'Be extra gentle with yourself while this wave passes through.',
    palette: {
      bg1: '#1b2230', bg2: '#242e42', bg3: '#1e2736',
      ink: '#e1e7f2', muted: '#99a8c4',
      surface: 'rgba(30, 38, 56, 0.62)',
      surfaceStrong: 'rgba(37, 47, 68, 0.84)',
      border: 'rgba(176, 198, 232, 0.14)',
      accent: '#8cb0e6',
      accentSoft: 'rgba(140, 176, 230, 0.15)',
      accentInk: '#131b2b',
      glow1: 'rgba(116, 148, 206, 0.24)',
      glow2: 'rgba(92, 118, 172, 0.20)',
      motifColor: '#9ab7e8',
      motifOpacity: '0.10',
      shadow: '0 22px 54px -24px rgba(0, 0, 0, 0.58)'
    },
    keywords: ['sad','down','cry','cried','crying','tears','lonely','alone','hurt','heartbroken','grief','miss','missing','empty','blue','heavy','low','disappointed','hopeless','lost','numb','dark','gloomy','ache','aching','unhappy','depressed','broken'],
    phrases: ['feel so alone','want to cry','miss them','feeling down','really hurt','so lonely','heavy heart','nothing feels right',"don't feel like"],
    suggestions: [
      ['Lower the bar today — doing only the essentials is completely enough.', 'Wrap yourself in something warm or wash your face with gentle water.', 'Reach out to one safe person, even with just a short text.', 'Let yourself feel it for 10 minutes without arguing with the sadness.'],
      ['Eat something simple and nourishing, even if you have little appetite.', 'Play quiet, comforting music or sit near natural daylight for a bit.', 'Write one sentence of kindness you would say to a close friend.', 'Remember: feelings move like weather; you don’t have to outrun the cloud.']
    ],
    toolType: 'anchor'
  },
  angry: {
    id: 'angry',
    label: 'Frustrated',
    icon: '▲',
    vibe: 'Deep ember & grounded clay',
    swatch: '#d97154',
    reflection: 'I can hear real heat and frustration here. Anger often points to a boundary or value that matters to you.',
    sub: 'Let the steam out safely before deciding how to respond.',
    palette: {
      bg1: '#281816', bg2: '#3a201c', bg3: '#241614',
      ink: '#f6e9e4', muted: '#c29c92',
      surface: 'rgba(48, 28, 25, 0.64)',
      surfaceStrong: 'rgba(58, 34, 30, 0.85)',
      border: 'rgba(232, 174, 158, 0.16)',
      accent: '#e38063',
      accentSoft: 'rgba(227, 128, 99, 0.16)',
      accentInk: '#24110d',
      glow1: 'rgba(218, 108, 76, 0.25)',
      glow2: 'rgba(186, 88, 66, 0.22)',
      motifColor: '#e8967c',
      motifOpacity: '0.09',
      shadow: '0 22px 54px -24px rgba(0, 0, 0, 0.58)'
    },
    keywords: ['angry','anger','mad','furious','frustrated','frustrating','annoyed','annoying','irritated','hate','unfair','rage','pissed','livid','upset','bitter','resent','argument','fight','yell','scream','boiling','disrespected'],
    phrases: ['so angry','fed up','sick of','so unfair','drives me crazy','makes me mad','so frustrated',"can't stand",'losing my patience','pushed my limits','so mad'],
    suggestions: [
      ['Wait before sending any reply — give yourself at least a 20-minute buffer.', 'Use the release box below to vent the raw thought and let it fade.', 'Move the tension physically: a brisk walk, shaking out your arms, or cold water.', 'Ask yourself: what boundary feels crossed right now?'],
      ['Drop your tongue from the roof of your mouth and relax your jaw.', 'Write what you actually need underneath the frustration.', 'Separate the person from the situation if it helps you think clearly.', 'Take 5 slow exhales before choosing your next word.']
    ],
    toolType: 'release'
  },
  overwhelmed: {
    id: 'overwhelmed',
    label: 'Overwhelmed',
    icon: '☰',
    vibe: 'Warm dusk moss & taupe',
    swatch: '#b89d78',
    reflection: 'You are carrying too much at once. You do not have to hold all of it in your head together.',
    sub: 'Drop the mental tabs — pick just one gentle next thing.',
    palette: {
      bg1: '#24221f', bg2: '#312d28', bg3: '#211f1c',
      ink: '#ede8e0', muted: '#a99f91',
      surface: 'rgba(42, 39, 34, 0.64)',
      surfaceStrong: 'rgba(50, 46, 40, 0.85)',
      border: 'rgba(218, 206, 188, 0.14)',
      accent: '#c8ab83',
      accentSoft: 'rgba(200, 171, 131, 0.15)',
      accentInk: '#201c16',
      glow1: 'rgba(196, 166, 126, 0.22)',
      glow2: 'rgba(148, 138, 118, 0.22)',
      motifColor: '#d0ba98',
      motifOpacity: '0.09',
      shadow: '0 22px 54px -24px rgba(0, 0, 0, 0.56)'
    },
    keywords: ['overwhelmed','tired','exhausted','drained','burnout','busy','swamped','behind','deadline','deadlines','pressure','heavy','confused','stuck','foggy','sleepy','weary','drowning','stretched','chaos','chaotic','exhausting'],
    phrases: ['too much','burned out','burnt out','so tired','so exhausted','falling behind',"can't keep up",'cant keep up','brain is fried','need a break','stretched thin',"can't cope",'worn out'],
    suggestions: [
      ['Write down everything swirling in your head, then pick ONLY ONE to care about today.', 'Pause for 5 minutes away from every screen — lie back or close your eyes.', 'Ask yourself what can safely be postponed or made smaller.', 'Drink water and eat something small — fatigue amplifies stress.'],
      ['Give yourself permission to do the “good enough” version.', 'Try the 4-4-6 breath below twice to unclench your nervous system.', 'Close open browser tabs you don’t need for the next hour.', 'If you need help, draft one short message asking for it.']
    ],
    toolType: 'breath'
  }
};

const EMOTION_ORDER = ['neutral', 'joy', 'calm', 'grateful', 'inspired', 'anxious', 'sad', 'angry', 'overwhelmed'];

const SAMPLE_NOTES = [
  {
    id: 'n-calm-1',
    title: 'Early morning with the window open',
    body: 'Everything in the house is quiet right now. The air smells slightly cool after last night and I finally feel like my shoulders dropped two inches. No rush, just slow breathing and a clear head before the day begins.',
    emotion: 'calm',
    autoMode: true,
    tipSet: 0,
    checked: [true, false, false, false],
    createdAt: Date.now() - 1000 * 60 * 55,
    updatedAt: Date.now() - 1000 * 60 * 55,
    anchor: ''
  },
  {
    id: 'n-joy-1',
    title: 'That unexpected laugh at lunch',
    body: 'We laughed so hard I almost forgot what was stressing me out all week. Honestly feeling so happy and light right now. It was the best little surprise and it completely made my day.',
    emotion: 'joy',
    autoMode: true,
    tipSet: 0,
    checked: [false, true, false, false],
    createdAt: Date.now() - 1000 * 60 * 60 * 6,
    updatedAt: Date.now() - 1000 * 60 * 60 * 6,
    anchor: ''
  },
  {
    id: 'n-anxious-1',
    title: 'Mind spinning before tomorrow',
    body: 'I keep overthinking every single detail about tomorrow’s presentation. My chest feels a bit tight and I’m worried I’ll forget what to say. What if I freeze up? I need to stop spiraling and get grounded.',
    emotion: 'anxious',
    autoMode: true,
    tipSet: 0,
    checked: [false, false, false, false],
    createdAt: Date.now() - 1000 * 60 * 60 * 24,
    updatedAt: Date.now() - 1000 * 60 * 60 * 24,
    anchor: ''
  },
  {
    id: 'n-grateful-1',
    title: 'Small kindness that stuck with me',
    body: 'A friend dropped by just to check in and brought warm tea. I feel so lucky and grateful for the people who care without making a big deal out of it. My heart feels really warm tonight.',
    emotion: 'grateful',
    autoMode: true,
    tipSet: 0,
    checked: [false, false, false, false],
    createdAt: Date.now() - 1000 * 60 * 60 * 48,
    updatedAt: Date.now() - 1000 * 60 * 60 * 48,
    anchor: ''
  },
  {
    id: 'n-sad-1',
    title: 'A quiet, heavy kind of evening',
    body: 'I just feel a little lonely and down today. Nothing dramatic happened, it’s just a heavy ache I can’t quite shake. I miss how easy things used to feel and I just want to sit quietly for a bit.',
    emotion: 'sad',
    autoMode: true,
    tipSet: 0,
    checked: [false, false, false, false],
    createdAt: Date.now() - 1000 * 60 * 60 * 78,
    updatedAt: Date.now() - 1000 * 60 * 60 * 78,
    anchor: 'Made a warm cup of tea and sat by the window.'
  },
  {
    id: 'n-angry-1',
    title: 'Running out of patience',
    body: 'I am honestly so frustrated and mad about how that meeting went. Everyone talked over the plan and it felt completely unfair. I’m fed up and trying not to fire off a sharp message right now.',
    emotion: 'angry',
    autoMode: true,
    tipSet: 0,
    checked: [true, false, false, false],
    createdAt: Date.now() - 1000 * 60 * 60 * 110,
    updatedAt: Date.now() - 1000 * 60 * 60 * 110,
    anchor: ''
  },
  {
    id: 'n-inspired-1',
    title: 'A new idea clicked into place',
    body: 'Suddenly I can see how to build that little weekend project I’ve been dreaming about! I feel energized and curious again. Can’t wait to sketch the first version and take one small step tonight.',
    emotion: 'inspired',
    autoMode: true,
    tipSet: 0,
    checked: [false, false, false, false],
    createdAt: Date.now() - 1000 * 60 * 60 * 140,
    updatedAt: Date.now() - 1000 * 60 * 60 * 140,
    anchor: ''
  }
];

const STARTER_PROMPTS = [
  'Today felt overwhelming because…',
  'I’m surprisingly grateful for…',
  'I feel anxious about what if…',
  'I’m honestly so happy and excited that…',
  'Everything feels calm and peaceful right now…',
  'I feel frustrated when…'
];

const STORAGE_KEY = 'moodnote_entries_v1';

const state = {
  notes: [],
  activeId: null,
  filter: 'all',
  search: '',
  detectTimer: null,
  saveTimer: null,
  breathTimer: null,
  breathRunning: false,
  stillnessTimer: null,
  stillnessLeft: 60
};

/* ---------- Utils ---------- */
function hashString(str) {
  let h = 2166136261;
  for (let i = 0; i < str.length; i++) {
    h ^= str.charCodeAt(i);
    h = Math.imul(h, 16777619);
  }
  return Math.abs(h);
}

function formatRelativeDate(ts) {
  const diff = Math.max(0, Date.now() - ts);
  const mins = Math.floor(diff / 60000);
  if (mins < 1) return 'Just now';
  if (mins < 60) return `${mins}m ago`;
  const hrs = Math.floor(mins / 60);
  if (hrs < 24) return `${hrs}h ago`;
  const days = Math.floor(hrs / 24);
  if (days === 1) return 'Yesterday';
  if (days < 7) return `${days}d ago`;
  return new Date(ts).toLocaleDateString(undefined, { month: 'short', day: 'numeric' });
}

function formatFullDate(ts) {
  return new Date(ts).toLocaleDateString(undefined, {
    weekday: 'long', month: 'short', day: 'numeric', hour: 'numeric', minute: '2-digit'
  });
}

function countWords(text) {
  const t = (text || '').trim();
  return t ? t.split(/\s+/).length : 0;
}

function escapeHtml(str) {
  return String(str)
    .replace(/&/g, '&amp;')
    .replace(/</g, '&lt;')
    .replace(/>/g, '&gt;')
    .replace(/"/g, '&quot;');
}

/* ---------- Emotion Detection ---------- */
function detectEmotion(title, body) {
  const cleaned = `${title || ''} ${body || ''}`.toLowerCase().replace(/[’']/g, "'").trim();
  if (!cleaned || cleaned.length < 3) {
    return { emotion: 'neutral', secondary: null, confidence: 0, matched: [] };
  }

  const scores = {};
  const matchedMap = {};

  for (const id of EMOTION_ORDER) {
    if (id === 'neutral') continue;
    const e = EMOTIONS[id];
    let score = 0;
    const hits = [];

    for (const phrase of e.phrases) {
      if (cleaned.includes(phrase)) {
        score += 3.2;
        hits.push(phrase);
      }
    }

    for (const kw of e.keywords) {
      const escaped = kw.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
      const m = cleaned.match(new RegExp(`\\b${escaped}\\b`, 'g'));
      if (m) {
        score += m.length * 1.6;
        if (!hits.includes(kw)) hits.push(kw);
      }
    }

    if ((id === 'joy' || id === 'inspired' || id === 'angry') && cleaned.includes('!') && score > 0) {
      score += 0.6;
    }

    if ((id === 'joy' || id === 'calm' || id === 'grateful' || id === 'inspired') && score > 0) {
      if (/\b(not|no|never|hardly|barely)\s+(really\s+|very\s+|so\s+)?(happy|calm|peaceful|grateful|excited|good|great|inspired)\b/.test(cleaned)) {
        score = Math.max(0, score - 2.2);
      }
    }

    scores[id] = score;
    matchedMap[id] = hits.slice(0, 4);
  }

  const ranked = Object.entries(scores).filter(([, s]) => s > 0).sort((a, b) => b[1] - a[1]);
  if (!ranked.length) {
    return { emotion: 'neutral', secondary: null, confidence: 0, matched: [] };
  }

  const [topId, topScore] = ranked[0];
  const secondary = ranked.length > 1 && ranked[1][1] >= topScore * 0.45 ? ranked[1][0] : null;
  const confidence = Math.min(98, Math.round(45 + topScore * 11));
  return { emotion: topId, secondary, confidence, matched: matchedMap[topId] };
}

/* ---------- Ambient Motifs ---------- */
function getMotifSVG(emotionId) {
  switch (emotionId) {
    case 'joy':
      return `<g fill="none" stroke="currentColor" stroke-width="1.5" class="motif-pulse">
        <circle cx="960" cy="180" r="140"/>
        <circle cx="960" cy="180" r="240" stroke-dasharray="10 14"/>
        <circle cx="960" cy="180" r="360" opacity="0.7"/>
        <circle cx="960" cy="180" r="500" opacity="0.45"/>
      </g>`;
    case 'calm':
      return `<g fill="none" stroke="currentColor" stroke-width="1.6" class="motif-pulse">
        <path d="M-80 260 Q 260 190 600 260 T 1280 260"/>
        <path d="M-80 390 Q 260 320 600 390 T 1280 390" opacity="0.8"/>
        <path d="M-80 520 Q 260 450 600 520 T 1280 520" opacity="0.65"/>
        <path d="M-80 650 Q 260 580 600 650 T 1280 650" opacity="0.5"/>
        <circle cx="280" cy="700" r="160" opacity="0.4"/>
        <circle cx="280" cy="700" r="240" opacity="0.25"/>
      </g>`;
    case 'grateful':
      return `<g fill="none" stroke="currentColor" stroke-width="1.4" class="motif-pulse">
        <ellipse cx="940" cy="460" rx="180" ry="70" transform="rotate(-20 940 460)"/>
        <ellipse cx="940" cy="460" rx="180" ry="70" transform="rotate(40 940 460)"/>
        <ellipse cx="940" cy="460" rx="180" ry="70" transform="rotate(100 940 460)"/>
        <circle cx="260" cy="240" r="110" opacity="0.5"/>
        <circle cx="260" cy="240" r="190" opacity="0.35"/>
      </g>`;
    case 'inspired':
      return `<g fill="none" stroke="currentColor" stroke-width="1.4">
        <line x1="120" y1="900" x2="1080" y2="-40"/>
        <line x1="300" y1="900" x2="1220" y2="20" opacity="0.7"/>
        <line x1="-60" y1="780" x2="860" y2="-60" opacity="0.6"/>
        <polygon points="880,260 900,320 960,340 900,360 880,420 860,360 800,340 860,320" opacity="0.8"/>
        <polygon points="340,180 352,216 388,228 352,240 340,276 328,240 292,228 328,216" opacity="0.55"/>
      </g>`;
    case 'anxious':
      return `<g fill="none" stroke="currentColor" stroke-width="1.5" class="motif-pulse">
        <circle cx="620" cy="450" r="190"/>
        <circle cx="620" cy="450" r="290" stroke-dasharray="14 18"/>
        <circle cx="620" cy="450" r="410" opacity="0.65"/>
        <circle cx="620" cy="450" r="540" opacity="0.4"/>
      </g>`;
    case 'sad':
      return `<g fill="none" stroke="currentColor" stroke-width="1.4" class="motif-rain" stroke-linecap="round">
        <line x1="140" y1="40" x2="110" y2="200"/>
        <line x1="320" y1="160" x2="290" y2="320"/>
        <line x1="510" y1="-20" x2="480" y2="140"/>
        <line x1="720" y1="220" x2="690" y2="380"/>
        <line x1="940" y1="80" x2="910" y2="240"/>
        <line x1="1100" y1="260" x2="1070" y2="420"/>
        <line x1="220" y1="460" x2="190" y2="620"/>
        <line x1="460" y1="540" x2="430" y2="700"/>
        <line x1="680" y1="600" x2="650" y2="760"/>
        <line x1="880" y1="480" x2="850" y2="640"/>
        <line x1="1040" y1="640" x2="1010" y2="800"/>
      </g>`;
    case 'angry':
      return `<g fill="none" stroke="currentColor" stroke-width="1.5">
        <path d="M0 720 L 240 520 L 480 680 L 760 460 L 1020 650 L 1240 480" opacity="0.75"/>
        <path d="M0 800 L 280 610 L 540 760 L 820 550 L 1080 730 L 1240 600" opacity="0.5"/>
        <circle cx="960" cy="220" r="140" opacity="0.35"/>
      </g>`;
    case 'overwhelmed':
      return `<g fill="none" stroke="currentColor" stroke-width="1.5">
        <line x1="80" y1="220" x2="1120" y2="220" opacity="0.45"/>
        <line x1="160" y1="360" x2="1040" y2="360" opacity="0.6"/>
        <line x1="240" y1="500" x2="960" y2="500" opacity="0.75"/>
        <line x1="320" y1="640" x2="880" y2="640" opacity="0.55"/>
        <line x1="400" y1="780" x2="800" y2="780" opacity="0.35"/>
      </g>`;
    default:
      return `<g fill="none" stroke="currentColor" stroke-width="1.3">
        <circle cx="920" cy="240" r="220" opacity="0.6"/>
        <circle cx="240" cy="680" r="190" opacity="0.5"/>
      </g>`;
  }
}

/* ---------- Apply Dynamic Theme ---------- */
function applyTheme(note) {
  const emotionId = (note && EMOTIONS[note.emotion]) ? note.emotion : 'neutral';
  const emo = EMOTIONS[emotionId];
  const p = emo.palette;
  const root = document.documentElement.style;

  const seed = hashString(note ? note.id : 'moodnote');
  const bx1 = 12 + (seed % 32);
  const by1 = 10 + ((seed >> 3) % 34);
  const bx2 = 58 + ((seed >> 5) % 34);
  const by2 = 56 + ((seed >> 7) % 34);
  const rot = ((seed >> 9) % 24) - 12;

  root.setProperty('--mn-bg-1', p.bg1);
  root.setProperty('--mn-bg-2', p.bg2);
  root.setProperty('--mn-bg-3', p.bg3);
  root.setProperty('--mn-ink', p.ink);
  root.setProperty('--mn-muted', p.muted);
  root.setProperty('--mn-surface', p.surface);
  root.setProperty('--mn-surface-strong', p.surfaceStrong);
  root.setProperty('--mn-border', p.border);
  root.setProperty('--mn-accent', p.accent);
  root.setProperty('--mn-accent-soft', p.accentSoft);
  root.setProperty('--mn-accent-ink', p.accentInk);
  root.setProperty('--mn-glow-1', p.glow1);
  root.setProperty('--mn-glow-2', p.glow2);
  root.setProperty('--mn-motif-color', p.motifColor);
  root.setProperty('--mn-motif-opacity', p.motifOpacity);
  root.setProperty('--mn-shadow', p.shadow);
  root.setProperty('--blob-x-1', `${bx1}%`);
  root.setProperty('--blob-y-1', `${by1}%`);
  root.setProperty('--blob-x-2', `${bx2}%`);
  root.setProperty('--blob-y-2', `${by2}%`);
  root.setProperty('--blob-rot', `${rot}deg`);

  const metaTheme = document.getElementById('meta-theme-color');
  if (metaTheme) metaTheme.setAttribute('content', p.bg1);

  const motifEl = document.getElementById('ambient-motif');
  if (motifEl.dataset.emotion !== emotionId) {
    motifEl.dataset.emotion = emotionId;
    motifEl.innerHTML = getMotifSVG(emotionId);
  }

  const sigEl = document.getElementById('note-signature');
  if (sigEl) {
    const code = (seed % 900) + 100;
    sigEl.textContent = `${emo.id.toUpperCase()}-${code} · ${rot >= 0 ? '+' : ''}${rot}°`;
  }
}

/* ---------- Storage ---------- */
function loadState() {
  try {
    const saved = localStorage.getItem(STORAGE_KEY);
    if (saved) {
      const parsed = JSON.parse(saved);
      if (Array.isArray(parsed) && parsed.length) {
        state.notes = parsed;
        state.activeId = parsed[0].id;
        return;
      }
    }
  } catch (_) {}
  state.notes = SAMPLE_NOTES.map(n => ({ ...n, checked: [...n.checked] }));
  state.activeId = state.notes[0].id;
}

function saveState() {
  try {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(state.notes));
  } catch (_) {}
}

function getActiveNote() {
  return state.notes.find(n => n.id === state.activeId) || state.notes[0] || null;
}

function showSavedStatus(text) {
  const el = document.getElementById('save-status');
  if (el) el.textContent = text;
}

/* ---------- Rendering ---------- */
function renderFilterChips() {
  const container = document.getElementById('filter-chips');
  const used = ['all', ...EMOTION_ORDER.filter(id => state.notes.some(n => n.emotion === id))];

  container.innerHTML = used.map(id => {
    const active = state.filter === id;
    const label = id === 'all' ? `All (${state.notes.length})` : EMOTIONS[id].label;
    const dot = id === 'all' ? '' : `<span class="swatch-dot" style="background:${EMOTIONS[id].swatch}"></span>`;
    const style = active
      ? 'background:var(--mn-accent);color:var(--mn-accent-ink);border-color:transparent;'
      : 'background:var(--mn-surface-strong);color:var(--mn-ink);';
    return `<button type="button" class="filter-chip" data-filter="${id}" style="${style}">${dot}${label}</button>`;
  }).join('');

  container.querySelectorAll('button').forEach(btn => {
    btn.addEventListener('click', () => {
      state.filter = btn.dataset.filter;
      renderFilterChips();
      renderNotesList();
    });
  });
}

function renderNotesList() {
  const container = document.getElementById('notes-list');
  const q = state.search.trim().toLowerCase();

  const filtered = state.notes
    .filter(n => state.filter === 'all' || n.emotion === state.filter)
    .filter(n => !q || (n.title + ' ' + n.body + ' ' + EMOTIONS[n.emotion].label).toLowerCase().includes(q))
    .sort((a, b) => b.updatedAt - a.updatedAt);

  if (!filtered.length) {
    container.innerHTML = `
      <div class="empty-state mn-muted">
        <p style="margin:0 0 8px;">No notes match right now.</p>
        <button type="button" id="empty-new-btn" class="btn-link mn-accent-text">Write a new note</button>
      </div>`;
    const btn = document.getElementById('empty-new-btn');
    if (btn) btn.addEventListener('click', createNewNote);
    renderSummary();
    return;
  }

  container.innerHTML = filtered.map(n => {
    const emo = EMOTIONS[n.emotion] || EMOTIONS.neutral;
    const active = n.id === state.activeId;
    const preview = (n.body || '').trim().replace(/\s+/g, ' ').slice(0, 76) || 'Empty note — write how you feel…';
    const title = (n.title || '').trim() || 'Untitled note';
    const doneCount = (n.checked || []).filter(Boolean).length;

    const cardStyle = active
      ? 'background:var(--mn-surface-strong);border-color:var(--mn-accent);box-shadow:var(--mn-shadow);color:var(--mn-ink);'
      : `background:linear-gradient(135deg,${emo.palette.bg1}dd,${emo.palette.bg2}dd);border-color:${emo.palette.border};color:${emo.palette.ink};`;
    const moodColor = active ? 'var(--mn-accent)' : emo.palette.accent;
    const mutedColor = active ? 'var(--mn-muted)' : emo.palette.muted;

    return `
      <button type="button" class="note-card" data-note-id="${n.id}" style="${cardStyle}">
        <div class="note-card-top">
          <span class="note-card-mood" style="color:${moodColor};">
            <span class="swatch-dot" style="background:${emo.swatch};"></span>
            ${emo.label}
          </span>
          <span class="note-card-date" style="color:${mutedColor};">${formatRelativeDate(n.updatedAt)}</span>
        </div>
        <div class="note-card-title font-serif">${escapeHtml(title)}</div>
        <p class="note-card-snippet" style="color:${mutedColor};">${escapeHtml(preview)}</p>
        ${doneCount > 0 ? `<div class="note-card-done" style="color:${mutedColor};">✓ ${doneCount} action${doneCount > 1 ? 's' : ''} done</div>` : ''}
      </button>`;
  }).join('');

  container.querySelectorAll('[data-note-id]').forEach(btn => {
    btn.addEventListener('click', () => {
      selectNote(btn.dataset.noteId);
      openMobileEditor();
    });
  });

  renderSummary();
}

function renderSummary() {
  const el = document.getElementById('mood-summary');
  const counts = {};
  for (const n of state.notes) {
    if (n.emotion !== 'neutral') counts[n.emotion] = (counts[n.emotion] || 0) + 1;
  }
  const top = Object.entries(counts).sort((a, b) => b[1] - a[1])[0];
  el.innerHTML = `<span>${state.notes.length} note${state.notes.length === 1 ? '' : 's'}</span>` +
    (top ? `<span>· Most felt: <strong style="color:var(--mn-ink);font-weight:600;">${EMOTIONS[top[0]].label}</strong></span>` : '');
}

function renderEmotionPopover() {
  const grid = document.getElementById('emotion-popover-grid');
  const note = getActiveNote();
  if (!note) return;

  grid.innerHTML = EMOTION_ORDER.map(id => {
    const e = EMOTIONS[id];
    const selected = note.emotion === id;
    return `
      <button type="button" class="popover-option" data-pick-emotion="${id}" style="${selected ? 'background:var(--mn-accent-soft);' : ''}">
        <span class="popover-option-left">
          <span class="popover-swatch" style="background:linear-gradient(135deg,${e.palette.bg1},${e.palette.bg2});box-shadow:inset 0 0 0 2px ${e.swatch};"></span>
          <span style="font-weight:500;">${e.label}</span>
        </span>
        <span class="mn-muted">${e.icon}</span>
      </button>`;
  }).join('');

  grid.querySelectorAll('[data-pick-emotion]').forEach(btn => {
    btn.addEventListener('click', () => {
      const picked = btn.dataset.pickEmotion;
      note.emotion = picked;
      note.autoMode = false;
      note.updatedAt = Date.now();
      saveState();
      applyTheme(note);
      renderEditorHeader(note);
      renderReflection(note, { emotion: picked, secondary: null, confidence: 100, matched: [] });
      renderGuide(note, { emotion: picked, secondary: null, confidence: 100, matched: [] });
      renderFilterChips();
      renderNotesList();
      closePopover();
    });
  });
}

function renderEditorHeader(note) {
  const emo = EMOTIONS[note.emotion] || EMOTIONS.neutral;
  document.getElementById('current-emotion-swatch').style.background = emo.swatch;
  document.getElementById('current-emotion-label').textContent = emo.label;
  document.getElementById('current-mode-tag').textContent = note.autoMode ? '· Auto' : '· Chosen';
  document.getElementById('note-date-display').textContent = formatFullDate(note.updatedAt);
  const wc = countWords(note.body);
  document.getElementById('note-word-count').textContent = `${wc} word${wc === 1 ? '' : 's'}`;
}

function renderReflection(note, detection) {
  const emo = EMOTIONS[note.emotion] || EMOTIONS.neutral;
  document.getElementById('reflection-icon').textContent = emo.icon;
  document.getElementById('reflection-text').textContent = emo.reflection;
  document.getElementById('reflection-sub').textContent = emo.sub;

  const secEl = document.getElementById('note-secondary-mood');
  if (detection && detection.secondary && note.autoMode) {
    secEl.classList.remove('hidden');
    secEl.textContent = `· also hints of ${EMOTIONS[detection.secondary].label.toLowerCase()}`;
  } else {
    secEl.classList.add('hidden');
  }

  const starterWrap = document.getElementById('starter-prompts');
  if (!(note.body || '').trim()) {
    starterWrap.classList.remove('hidden');
    const chipRow = document.getElementById('starter-chips');
    chipRow.innerHTML = STARTER_PROMPTS.map(p =>
      `<button type="button" class="starter-chip mn-accent-soft" data-prompt="${escapeHtml(p)}">${escapeHtml(p)}</button>`
    ).join('');
    chipRow.querySelectorAll('button').forEach(btn => {
      btn.addEventListener('click', () => {
        const bodyEl = document.getElementById('note-body');
        bodyEl.value = btn.dataset.prompt + ' ';
        bodyEl.focus();
        handleTextChange();
      });
    });
  } else {
    starterWrap.classList.add('hidden');
  }
}

function renderGuide(note, detection) {
  const emo = EMOTIONS[note.emotion] || EMOTIONS.neutral;
  document.getElementById('guide-emotion-name').textContent = emo.label;
  document.getElementById('guide-emotion-vibe').textContent = emo.vibe;

  const orb = document.getElementById('guide-theme-orb');
  orb.style.background = `linear-gradient(135deg,${emo.palette.bg1},${emo.palette.bg2})`;
  orb.style.color = emo.swatch;
  orb.textContent = emo.icon;

  const confEl = document.getElementById('guide-confidence');
  if (!note.autoMode) {
    confEl.textContent = 'Custom theme';
  } else if (detection && detection.confidence > 0) {
    confEl.textContent = `${detection.confidence}% match`;
  } else {
    confEl.textContent = 'Waiting for words';
  }

  const kwEl = document.getElementById('guide-keywords');
  if (note.autoMode && detection && detection.matched && detection.matched.length) {
    kwEl.classList.remove('hidden');
    kwEl.innerHTML = `Picked up from: <strong style="color:var(--mn-ink);font-weight:600;">${detection.matched.map(escapeHtml).join(', ')}</strong>`;
  } else {
    kwEl.classList.add('hidden');
  }

  const setIdx = (note.tipSet || 0) % emo.suggestions.length;
  const tips = emo.suggestions[setIdx];
  if (!Array.isArray(note.checked) || note.checked.length !== tips.length) {
    note.checked = tips.map(() => false);
  }

  const listEl = document.getElementById('suggestions-list');
  listEl.innerHTML = tips.map((tip, i) => {
    const done = !!note.checked[i];
    return `
      <label class="tip-item ${done ? 'done' : ''}">
        <input type="checkbox" class="mn-check" data-tip-idx="${i}" ${done ? 'checked' : ''} />
        <span class="tip-text">${escapeHtml(tip)}</span>
      </label>`;
  }).join('');

  listEl.querySelectorAll('[data-tip-idx]').forEach(cb => {
    cb.addEventListener('change', () => {
      note.checked[Number(cb.dataset.tipIdx)] = cb.checked;
      saveState();
      renderGuide(note, detection);
      renderNotesList();
    });
  });

  renderMicroTool(note, emo);
}

function stopActiveTimers() {
  if (state.breathTimer) { clearTimeout(state.breathTimer); state.breathTimer = null; }
  state.breathRunning = false;
  if (state.stillnessTimer) { clearInterval(state.stillnessTimer); state.stillnessTimer = null; }
}

function renderMicroTool(note, emo) {
  stopActiveTimers();
  const wrap = document.getElementById('micro-tool-card');

  if (emo.toolType === 'breath') {
    wrap.innerHTML = `
      <div class="guide-card-top">
        <span class="micro-tool-title">Guided Breath</span>
        <span class="mn-muted" style="font-size:12px;">4 · 4 · 6</span>
      </div>
      <div class="breath-wrap">
        <div id="breath-ring" class="breath-circle"><span id="breath-label">Ready</span></div>
        <button id="breath-toggle-btn" type="button" class="tool-btn tool-btn-pill mn-accent-bg">Start breathing</button>
      </div>`;
    document.getElementById('breath-toggle-btn').addEventListener('click', toggleBreath);
  } else if (emo.toolType === 'release') {
    wrap.innerHTML = `
      <span class="micro-tool-title">Let Off Steam</span>
      <p class="micro-tool-desc mn-muted">Write the unfiltered thought you don’t want to keep, then release it.</p>
      <textarea id="vent-box" rows="2" placeholder="Say it raw here…" class="tool-input"></textarea>
      <button id="vent-release-btn" type="button" class="tool-btn mn-accent-bg">Release &amp; fade away</button>`;
    document.getElementById('vent-release-btn').addEventListener('click', () => {
      const box = document.getElementById('vent-box');
      if (!box.value.trim()) return;
      box.classList.add('shred-fade');
      setTimeout(() => {
        box.value = '';
        box.classList.remove('shred-fade');
        box.placeholder = 'Released. Take one slow breath.';
      }, 680);
    });
  } else if (emo.toolType === 'anchor') {
    wrap.innerHTML = `
      <span class="micro-tool-title">One Small Kindness</span>
      <p class="micro-tool-desc mn-muted">Save one tiny comforting thing you can give yourself today.</p>
      <input id="anchor-input" type="text" value="${escapeHtml(note.anchor || '')}" placeholder="e.g. Early bedtime, warm shower…" class="tool-input" />
      <span id="anchor-saved" class="mn-accent-text hidden" style="font-size:12px;">Saved inside this note ✓</span>`;
    const input = document.getElementById('anchor-input');
    input.addEventListener('input', () => {
      note.anchor = input.value;
      saveState();
      document.getElementById('anchor-saved').classList.remove('hidden');
    });
  } else if (emo.toolType === 'stillness') {
    state.stillnessLeft = 60;
    wrap.innerHTML = `
      <div class="guide-card-top">
        <span class="micro-tool-title">60-Second Pause</span>
        <span id="stillness-readout" class="signature-code mn-accent-text" style="font-size:12px;">1:00</span>
      </div>
      <p class="micro-tool-desc mn-muted">Sit still, soften your gaze, and protect this quiet minute.</p>
      <button id="stillness-btn" type="button" class="tool-btn mn-accent-bg">Begin quiet minute</button>`;
    document.getElementById('stillness-btn').addEventListener('click', toggleStillness);
  } else if (emo.toolType === 'spark') {
    wrap.innerHTML = `
      <span class="micro-tool-title">Keep This Spark</span>
      <p class="micro-tool-desc mn-muted">Add a one-line highlight or tiny next step directly to your note.</p>
      <button id="append-spark-btn" type="button" class="tool-btn mn-accent-bg">+ Add highlight line</button>`;
    document.getElementById('append-spark-btn').addEventListener('click', () => {
      const bodyEl = document.getElementById('note-body');
      const prefix = emo.id === 'inspired' ? '\n\nNext tiny step: ' : '\n\nOne thing I want to remember: ';
      bodyEl.value = (bodyEl.value || '').trimEnd() + prefix;
      bodyEl.focus();
      bodyEl.setSelectionRange(bodyEl.value.length, bodyEl.value.length);
      handleTextChange();
    });
  } else {
    wrap.innerHTML = `
      <span class="micro-tool-title">How Theme Shifts Work</span>
      <p class="micro-tool-desc mn-muted">Write a few sentences about your day. Moodnote detects your feeling, shifts the entire backdrop, and remembers that exact theme for this note.</p>`;
  }
}

function toggleBreath() {
  const btn = document.getElementById('breath-toggle-btn');
  const ring = document.getElementById('breath-ring');
  const label = document.getElementById('breath-label');
  if (!btn || !ring || !label) return;

  if (state.breathRunning) {
    stopActiveTimers();
    btn.textContent = 'Start breathing';
    label.textContent = 'Ready';
    ring.style.transform = 'scale(1)';
    return;
  }

  state.breathRunning = true;
  btn.textContent = 'Stop';
  const phases = [
    { text: 'Inhale', ms: 4000, scale: 'scale(1.24)' },
    { text: 'Hold', ms: 4000, scale: 'scale(1.24)' },
    { text: 'Exhale', ms: 6000, scale: 'scale(0.90)' }
  ];
  let idx = 0;

  function step() {
    if (!state.breathRunning) return;
    const p = phases[idx % phases.length];
    label.textContent = p.text;
    ring.style.transform = p.scale;
    idx++;
    state.breathTimer = setTimeout(step, p.ms);
  }
  step();
}

function toggleStillness() {
  const btn = document.getElementById('stillness-btn');
  const readout = document.getElementById('stillness-readout');
  if (!btn || !readout) return;

  if (state.stillnessTimer) {
    clearInterval(state.stillnessTimer);
    state.stillnessTimer = null;
    btn.textContent = 'Resume pause';
    return;
  }

  if (state.stillnessLeft <= 0) state.stillnessLeft = 60;
  btn.textContent = 'Pause timer';
  state.stillnessTimer = setInterval(() => {
    state.stillnessLeft--;
    const s = Math.max(0, state.stillnessLeft);
    const mins = Math.floor(s / 60);
    const secs = s % 60;
    readout.textContent = `${mins}:${secs < 10 ? '0' : ''}${secs}`;
    if (s <= 0) {
      clearInterval(state.stillnessTimer);
      state.stillnessTimer = null;
      readout.textContent = 'Done ✓';
      btn.textContent = 'Start again';
    }
  }, 1000);
}

/* ---------- Note Actions ---------- */
function selectNote(id) {
  const note = state.notes.find(n => n.id === id);
  if (!note) return;
  state.activeId = id;

  document.getElementById('note-title').value = note.title || '';
  document.getElementById('note-body').value = note.body || '';
  hideDeleteConfirm();
  closePopover();

  const det = note.autoMode
    ? detectEmotion(note.title, note.body)
    : { emotion: note.emotion, secondary: null, confidence: 100, matched: [] };

  applyTheme(note);
  renderEditorHeader(note);
  renderReflection(note, det);
  renderGuide(note, det);
  renderNotesList();
}

function createNewNote() {
  const newNote = {
    id: 'n-' + Date.now() + '-' + Math.floor(Math.random() * 1000),
    title: '',
    body: '',
    emotion: 'neutral',
    autoMode: true,
    tipSet: 0,
    checked: [false, false, false, false],
    createdAt: Date.now(),
    updatedAt: Date.now(),
    anchor: ''
  };
  state.notes.unshift(newNote);
  state.filter = 'all';
  state.search = '';
  document.getElementById('search-input').value = '';
  document.getElementById('clear-search-btn').classList.add('hidden');
  saveState();
  renderFilterChips();
  selectNote(newNote.id);
  openMobileEditor();
  document.getElementById('note-body').focus();
}

function handleTextChange() {
  const note = getActiveNote();
  if (!note) return;

  note.title = document.getElementById('note-title').value;
  note.body = document.getElementById('note-body').value;
  note.updatedAt = Date.now();
  showSavedStatus('Listening…');

  const wc = countWords(note.body);
  document.getElementById('note-word-count').textContent = `${wc} word${wc === 1 ? '' : 's'}`;

  clearTimeout(state.saveTimer);
  state.saveTimer = setTimeout(() => {
    saveState();
    showSavedStatus('Saved');
  }, 260);

  clearTimeout(state.detectTimer);
  state.detectTimer = setTimeout(() => {
    const det = detectEmotion(note.title, note.body);
    if (note.autoMode) {
      const changed = note.emotion !== det.emotion;
      note.emotion = det.emotion;
      if (changed) {
        note.checked = [false, false, false, false];
        note.tipSet = 0;
        applyTheme(note);
        renderFilterChips();
      }
      renderEditorHeader(note);
      renderReflection(note, det);
      renderGuide(note, det);
    } else {
      renderReflection(note, { emotion: note.emotion, secondary: null, confidence: 100, matched: [] });
    }
    renderNotesList();
    saveState();
  }, 220);
}

function deleteActiveNote() {
  if (state.notes.length <= 1) {
    const n = state.notes[0];
    n.title = '';
    n.body = '';
    n.emotion = 'neutral';
    n.autoMode = true;
    n.checked = [false, false, false, false];
    n.updatedAt = Date.now();
    n.anchor = '';
    saveState();
    renderFilterChips();
    selectNote(n.id);
    return;
  }
  state.notes = state.notes.filter(n => n.id !== state.activeId);
  state.activeId = state.notes[0].id;
  saveState();
  renderFilterChips();
  selectNote(state.activeId);
}

function exportNotes() {
  const blob = new Blob([JSON.stringify(state.notes, null, 2)], { type: 'application/json' });
  const url = URL.createObjectURL(blob);
  const a = document.createElement('a');
  a.href = url;
  a.download = `moodnote-backup-${new Date().toISOString().slice(0, 10)}.json`;
  a.click();
  setTimeout(() => URL.revokeObjectURL(url), 1000);
}

/* ---------- UI Helpers ---------- */
function closePopover() {
  document.getElementById('emotion-popover').classList.add('hidden');
  document.getElementById('emotion-picker-btn').setAttribute('aria-expanded', 'false');
}

function hideDeleteConfirm() {
  document.getElementById('delete-confirm').classList.add('hidden');
  document.getElementById('delete-note-btn').classList.remove('hidden');
}

function openMobileEditor() {
  if (window.innerWidth < 768) {
    document.getElementById('sidebar-pane').classList.add('mobile-hidden');
    document.getElementById('editor-pane').classList.remove('mobile-hidden');
  }
}

function openMobileList() {
  if (window.innerWidth < 768) {
    document.getElementById('editor-pane').classList.add('mobile-hidden');
    document.getElementById('sidebar-pane').classList.remove('mobile-hidden');
    document.getElementById('guide-pane').classList.remove('open');
  }
}

/* ---------- Init ---------- */
function init() {
  loadState();
  renderFilterChips();
  selectNote(state.activeId);

  document.getElementById('new-note-btn').addEventListener('click', createNewNote);
  document.getElementById('note-title').addEventListener('input', handleTextChange);
  document.getElementById('note-body').addEventListener('input', handleTextChange);
  document.getElementById('export-btn').addEventListener('click', exportNotes);

  const searchInput = document.getElementById('search-input');
  const clearSearch = document.getElementById('clear-search-btn');
  searchInput.addEventListener('input', () => {
    state.search = searchInput.value;
    clearSearch.classList.toggle('hidden', !state.search);
    renderNotesList();
  });
  clearSearch.addEventListener('click', () => {
    searchInput.value = '';
    state.search = '';
    clearSearch.classList.add('hidden');
    renderNotesList();
  });

  document.getElementById('emotion-picker-btn').addEventListener('click', (e) => {
    e.stopPropagation();
    const pop = document.getElementById('emotion-popover');
    const willOpen = pop.classList.contains('hidden');
    if (willOpen) {
      renderEmotionPopover();
      pop.classList.remove('hidden');
      e.currentTarget.setAttribute('aria-expanded', 'true');
    } else {
      closePopover();
    }
  });

  document.getElementById('auto-detect-btn').addEventListener('click', () => {
    const note = getActiveNote();
    if (!note) return;
    note.autoMode = true;
    const det = detectEmotion(note.title, note.body);
    note.emotion = det.emotion;
    saveState();
    applyTheme(note);
    renderEditorHeader(note);
    renderReflection(note, det);
    renderGuide(note, det);
    renderFilterChips();
    renderNotesList();
    closePopover();
  });

  document.addEventListener('click', (e) => {
    if (!e.target.closest('#emotion-popover') && !e.target.closest('#emotion-picker-btn')) {
      closePopover();
    }
  });

  document.getElementById('refresh-tips-btn').addEventListener('click', () => {
    const note = getActiveNote();
    if (!note) return;
    const emo = EMOTIONS[note.emotion] || EMOTIONS.neutral;
    note.tipSet = ((note.tipSet || 0) + 1) % emo.suggestions.length;
    note.checked = emo.suggestions[note.tipSet].map(() => false);
    saveState();
    const det = note.autoMode
      ? detectEmotion(note.title, note.body)
      : { emotion: note.emotion, secondary: null, confidence: 100, matched: [] };
    renderGuide(note, det);
  });

  document.getElementById('delete-note-btn').addEventListener('click', () => {
    document.getElementById('delete-note-btn').classList.add('hidden');
    document.getElementById('delete-confirm').classList.remove('hidden');
  });
  document.getElementById('delete-no-btn').addEventListener('click', hideDeleteConfirm);
  document.getElementById('delete-yes-btn').addEventListener('click', () => {
    deleteActiveNote();
    hideDeleteConfirm();
  });

  document.getElementById('mobile-back-btn').addEventListener('click', openMobileList);
  document.getElementById('toggle-guide-btn').addEventListener('click', () => {
    document.getElementById('guide-pane').classList.add('open');
  });
  document.getElementById('close-guide-btn').addEventListener('click', () => {
    document.getElementById('guide-pane').classList.remove('open');
  });
}

init();
