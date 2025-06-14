grammar ShowProposal;

//To avoid accepting mixed versions
start: (ptVersion | enVersion | enVIPVersion) EOF;

ptVersion: ptHeader ptBody pageBreak ptAttachment;
enVersion: enHeader enBody pageBreak enAttachment;
enVIPVersion: enVIPHeader enVIPBody pageBreak enAttachment;


//PT Version
ptHeader: ptGreetings NEWLINE companyInfo NEWLINE+ ptIntroHeader NEWLINE ptProposal NEWLINE+;
ptBody: ptIntroBody NEWLINE+ ptEnsurance NEWLINE+ ptEnding NEWLINE+;
ptAttachment: ptAttachmentInfo NEWLINE+ ptLists;

//EN Version
enHeader: enGreetings NEWLINE companyInfo NEWLINE+ enIntroHeader NEWLINE enProposal NEWLINE+;
enBody: enIntroBody NEWLINE+ enEnsurance NEWLINE+ enEnding NEWLINE+;
enAttachment: enAttachmentInfo NEWLINE+ enLists;

//EN VIP Version
enVIPHeader: enVIPGreetings NEWLINE companyInfo NEWLINE+ enIntroHeader NEWLINE enProposal NEWLINE+;
enVIPBody: enVIPIntroBody NEWLINE+ enEnsurance NEWLINE+ enVIPEnding NEWLINE+;


//Greetings structure
ptGreetings: 'Exmos. Senhores';
enGreetings: 'Dear Sirs,';
enVIPGreetings: 'Dear,';

//Company information, same rules aplied to every version
companyInfo: (representativeName NEWLINE)? companyName NEWLINE companyAddress NEWLINE companyCode;
representativeName: (NAME | '[Customer Representative Name]');
companyName: (NAME | '[Company name]');
companyAddress: (STREET | '[Address with postal code and country]');
companyCode: (COMPANYCODE | '[VAT Number]');

//Title with reference number and date
ptIntroHeader: PTREFERENCE;
enIntroHeader: ENREFERENCE;
ptProposal: 'Proposta de Show';
enProposal: 'Show Proposal';

//Body intro content pt, en and enVIP
ptIntroBody:
            'A Shodrone tem o prazer de submeter à V/ apreciação uma proposta para execução de um show aéreo com drones, conforme descrição abaixo.' NEWLINE
            'A Shodrone é uma empresa que dá prioridade à segurança, pelo que usa a mais avançada tecnologia de IA para apoiar o desenvolvimento dos seus shows, sendo que todos os shows são prévia e cuidadosamente testados/simulados com a tecnologia AI-Test© antes de serem apresentados ao cliente. No link '
            (URL | PHLINK)
            ' encontra-se um vídeo com a simulação do show proposto.';
enIntroBody:
            'Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.' NEWLINE
            enBodyPart;
enVIPIntroBody:
            ENVIPBODY NEWLINE
            enBodyPart;

//Same for both versions en and enVIP
enBodyPart:
            'Shodrone is a company that prioritizes safety, which is why it uses the most advanced AI technology to support the development of its shows, with all shows being previously and carefully tested/simulated with AI-Test© technology before being presented to the client. In the link '
            (URL | PHLINK)
            ' there is a video with a simulation of the proposed show.';

//Ensurance paragraph pt, en and enVIP, en and enVIP are the same
ptEnsurance:
            'Com a aplicação do AI-Test©, um exclusivo da Shodrone, temos a confiança de oferecer um seguro de responsabilidade civil no valor de '
            (ENSURANCEPRICE | '[valor do seguro]')
            ' para o show. Os dados detalhados do show são apresentados em anexo.';
enEnsurance:
            'With the application of AI-Test©, a Shodrone exclusive, we are confident in offering liability insurance in the amount of '
            (ENSURANCEPRICE | '[insurance amount]')
            ' for the show. Detailed show data is presented in the attachment.';

//Ending Part pt, en and engVIP
ptEnding:
    'Estando certos que seremos alvo da V/ preferência.'    NEWLINE+
    'Subscrevemo-nos ao dispor.' NEWLINE+
    'Melhores cumprimentos,' NEWLINE+
    (NAME | '[CRM Manager Name]') NEWLINE
    'CRM Manager';
enEnding:
    'Being certain that we will be the target of your preference.'    NEWLINE+
    'We subscribe at your disposal.' NEWLINE+
    'Best regards,' NEWLINE+
    (NAME | '[CRM Manager Name]') NEWLINE
    'CRM Manager';
enVIPEnding:
    'Looking forward to hearing from you soon.'    NEWLINE+
    'Best regards,' NEWLINE+
    (NAME | '[CRM Manager Name]') NEWLINE
    'CRM Manager';

//Page break
pageBreak: ('[page break]' | '\f') NEWLINE+;

//Attachment Information pt, en and enVIP, en and enVIP are the same
ptAttachmentInfo:
                'Anexo – Detalhes do Show ' (DIGITS | '[show proposal number]') NEWLINE+
                'Local de realização – ' (COORDINATES | '[GPS coordinates of the location]') NEWLINE
                'Data – ' (DATE | '[date of the event]') NEWLINE
                'Hora – ' (TIME | '[time of the event]') NEWLINE
                'Duração – ' PTDURATION NEWLINE;
enAttachmentInfo:
                'Attachment – Show Details ' (DIGITS | '[show proposal number]') NEWLINE+
                'Location – ' (COORDINATES | '[GPS coordinates of the location]') NEWLINE
                'Date – ' (DATE | '[date of the event]') NEWLINE
                'Time – ' (TIME | '[time of the event]') NEWLINE
                'Duration – ' (ENDURATION | '[duration]') NEWLINE;

//Attachment List pt, en and enVIP, en and enVIP are the same
//Changed to help building a dynamic list while creating the file
ptLists:
        '#Lista de drones utilizados' NEWLINE
        droneList
        '#Lista de figuras' NEWLINE
        figureList;

enLists:
        '#List of used drones' NEWLINE
        droneList
        '#List of figures' NEWLINE
        figureList;

droneLine:
    (NAME | MODELFIGURESNAME | '[model]') ' – ' DRONEUNITS NEWLINE;

droneList:
    droneLine+
    ('...')? NEWLINE+
;

figureLine:
    (DIGITS | '[position in show]') ' – ' (NAME | MODELFIGURESNAME | '[figure name]') NEWLINE?;

figureList:
    figureLine+
    ('...')?;



// Lexer rules
DIGITS: DIGIT+;

//Coordinates of the show, valid example: 45°23'17.5"N 73°34'11.2"W
COORDINATES: [0-9]+ '°' [0-9]+ '\'' [0-9]+ ('.' [0-9]+)? '"' [NSEW] WS [0-9]+ '°' [0-9]+ '\'' [0-9]+ ('.' [0-9]+)? '"' [NSEW];

//Link to the video simulation
URL: ('http' 's'? '://')? 'www.' (LETTER | DIGIT | [-./])+;

//Name with one or more "words"
NAME: LETTER+ (WS LETTER+)*;

//Ensurance Price, valid examples: 0.12$, 12345,15€
ENSURANCEPRICE: [0-9]+ [.,] [0-9][0-9] [$€];

//To ensure is not mistaken with other lexer rules
PTREFERENCE: 'Referência ' (DIGITS ' / ' DATE | PHPROPOSALNUMBER ' / ' PHDATE);
ENREFERENCE: 'Reference ' (DIGITS ' / ' DATE | PHPROPOSALNUMBER ' / ' PHDATE);
PTDURATION: (DIGITS | PHDURATION) ' minutos';
DRONEUNITS: (PTDRONEUNITS | ENDRONEUNITS);
PTDRONEUNITS: (DIGITS | PHDRONEUNITS) ' unidades.';
ENDURATION: (DIGITS | PHDURATION) ' minutes';
ENDRONEUNITS: (DIGITS | PHDRONEUNITS) ' units.';
ENVIPBODY: (NAME | COMPANYNAME) ' is a VIP client and Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.';

//Place holders
PHPROPOSALNUMBER: '[proposal number]';
PHDATE: '[date]';
PHDURATION: '[duration]';
PHDRONEUNITS: '[quantity]';
COMPANYNAME: '[Company Name]';
PHMODELNAME: '[model]';
PHPOSITION: '[position in show]' ;
PHLINK: '[link to show video]' | '[link to show' '\'' 's simulation video]';

//Company NIF, mandatory to start with at least two letters
COMPANYCODE: [A-Z][A-Z] ([0-9]|[A-Z])*;

MODELFIGURESNAME: ([A-Za-z0-9_-]+ (WS? [A-Za-z0-9_-])*);

//Address info, mandatory to have the city mentioned
STREET: (LETTER | DIGIT)+ ( (WS | LETTER | DIGIT | [,º-]) )* CITY;
CITY: NAME;

//Date and Time, restrictions are verified, not allowed inexticense dates or hours (chosen hours range 00:00 - 23:59)
DATE: ([0-2][0-9]|'3'[0-1]) '/' ('0'[0-9]|'1'[0-2]) '/' ([1-2][0-9][0-9][0-9]);
TIME: ([0-1][0-9]|'2'[0-3]) ':' ([0-5][0-9]);


LETTER: [A-Za-zÀ-ÿ];
DIGIT: [0-9];

WS: [ \t]+ -> skip;
NEWLINE: '\r'? '\n';
