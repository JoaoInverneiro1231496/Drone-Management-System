//Not used in the system

grammar Proposal;

template: header body attachment EOF;

header: greetings companyInfo NEWLINE+ introHeader proposal NEWLINE+;
body: introBody NEWLINE+ ensurance NEWLINE+ ending NEWLINE+ managerName NEWLINE+ pageBreak NEWLINE+;
attachment: introAttachment NEWLINE+ lists;

// Header structure
greetings: ( 'Exmos. Senhores' | 'Dear,' | 'Dear Sirs,' ) NEWLINE;
companyInfo: companyName NEWLINE companyAddress NEWLINE companyCode NEWLINE;
companyName: NAME+ (NEWLINE NAME+)?;
companyAddress: STREET;
companyCode: COMPANYCODE;

introHeader: ('Referência ' | 'Reference ') REFINFO NEWLINE;
proposal: ('Proposta de Show' | 'Show Proposal') NEWLINE;

// Body content
introBody: (NAME+)?
    ('A Shodrone tem o prazer de submeter à V/ apreciação uma proposta para execução de um show aéreo com drones, conforme descrição abaixo. ' | 'Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.' | 'Example Name is a VIP client and Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.') NEWLINE
    ('A Shodrone é uma empresa que dá prioridade à segurança, pelo que usa a mais avançada tecnologia de IA para apoiar o desenvolvimento dos seus shows, sendo que todos os shows são prévia e cuidadosamente testados/simulados com a tecnologia AI-Test© antes de serem apresentados ao cliente. No link ' | 'Shodrone is a company that prioritizes safety, which is why it uses the most advanced AI technology to support the development of its shows, with all shows being previously and carefully tested/simulated with AI-Test© technology before being presented to the client. In the link ')
    URL
    (' encontra-se um vídeo com a simulação do show proposto.' | ' there is a video with a simulation of the proposed show.' | ' there is a video with a simulation of the proposed show.');

ensurance:
    ('Com a aplicação do AI-Test©, um exclusivo da Shodrone, temos a confiança de oferecer um seguro de responsabilidade civil no valor de ' | 'With the application of AI-Test©, a Shodrone exclusive, we are confident in offering liability insurance in the amount of ')
     ENSURANCEPRICE
     (' para o show. Os dados detalhados do show são apresentados em anexo.' | ' for the show. Detailed show data is presented in the attachment.');

ending:
    ('Estando certos que seremos alvo da V/ preferência.' | 'Being certain that we will be the target of your preference.' | 'Looking forward to hearing from you soon.')
    NEWLINE+
    ('Subscrevemo-nos ao dispor.' | 'We subscribe at your disposal.')?
    NEWLINE+
    ('Melhores cumprimentos,' | 'Best regards,');

managerName: NAME
    NEWLINE
    'CRM Manager';

pageBreak: '[page break]';

introAttachment: ('Anexo ' | 'Attachment ') DASH (' Detalhes do Show ' | ' Show Details ') PROPOSALNUMBER NEWLINE+
                ('Local de realização – ' | 'Location – ') COORDINATES NEWLINE
                ('Data – ' | 'Date – ') DATE NEWLINE
                ('Hora ' | 'Time ') DASH ' ' TIME NEWLINE
                ('Duração ' | 'Duration ') DASH ' ' DURATION NEWLINE;

lists: ('#Lista de drones utilizados' | '#List of used drones') NEWLINE
        (NAME ' ' DASH ' ' DRONEUNITS NEWLINE)+ NEWLINE+
        ('#Lista de figuras' | '#List of figures') NEWLINE
        (DIGIT ' ' DASH ' ' NAME (NEWLINE)?)+;

// Lexer rules
DRONEUNITS: DIGIT+ (' unidades.' | ' units.');
DASH: '–' | '-';
COORDINATES: [0-9]+ '°' [0-9]+ '\'' [0-9]+ ('.' [0-9]+)? '"' [NSEW] WS [0-9]+ '°' [0-9]+ '\'' [0-9]+ ('.' [0-9]+)? '"' [NSEW];
URL: 'www.' (LETTER | DIGIT | [-./])+;
NAME: LETTER+ (WS LETTER+)*;
LETTER: [A-Za-zÀ-ÿ];
DIGIT: [0-9];
ENSURANCEPRICE: [0-9]+ [.,] [0-9][0-9] [$€];
DURATION: DIGIT+ (' minutos' | ' minutes');

STREET: (LETTER | DIGIT | [º-])+ (WS (LETTER | DIGIT | [,º-])+)* CITY;
CITY: LETTER+ (WS LETTER+)*;

REFINFO: PROPOSALNUMBER WS? '/' WS? DATE;
PROPOSALNUMBER: DIGIT+;

COMPANYCODE: ([0-9]|[A-Z])+;
DATE: ([0-2][0-9]|'3'[0-1]) '/' ('0'[0-9]|'1'[0-2]) '/' ([1-2][0-9][0-9][0-9]);
TIME: ([0-1][0-9]|'2'[0-3]) ':' ([0-5][0-9]);

WS: [ \t]+ -> skip;
NEWLINE: '\r'? '\n';



grammar Proposal;

template: header body attachment EOF;

header: greetings NEWLINE companyInfo NEWLINE+ introHeader NEWLINE proposal NEWLINE+;
body: introBody NEWLINE+ ensurance NEWLINE+ ending NEWLINE+ managerName NEWLINE+ pageBreak NEWLINE+;
attachment: introAttachment NEWLINE+ lists;

// Header structure
greetings: GREETINGS;

companyInfo: CUSTOMER_REPRESENTATIVE_NAME?
                NEWLINE?
             COMPANY_NAME
                NEWLINE
             ADDRESS
                NEWLINE
             VAT_NUMBER;

introHeader: REFERENCE PROPOSAL_NUMBER_DATE;

proposal: SHOW_PROPOSAL;

introBody: COMPANY_NAME? INTRO
            NEWLINE
           BODY LINK VIDEO_TEXT;

ensurance: ENSURE INSURANCE_AMOUNT SHOW_DETAILS;

ending: ENDING
            NEWLINE+
        DISPOSAL?
            NEWLINE+
        REGARDS;

managerName: CRM_MANAGER_NAME
                NEWLINE
             CRM_MANAGER;

pageBreak: PAGE_BREAK;

introAttachment: ATTACHMENT SHOW_PROPOSAL_NUMBER
                     NEWLINE+
                 LOCATION GPS_COORDINATES
                     NEWLINE
                 DATE EVENT_DATE
                     NEWLINE
                 TIME EVENT_TIME
                     NEWLINE
                 DURATION DURATION_VALUE TIME_UNIT;

lists: DRONE_LIST
         NEWLINE
       DRONE_MODEL DASH DRONE_QUANTITY UNIT
         NEWLINE
       ELLIPSIS
         NEWLINE+
       FIGURE_LIST
         NEWLINE
       FIGURE_POSITION DASH FIGURE_NAME
         NEWLINE
       ELLIPSIS;
