grammar ProposalTemplate;

template: header body attachment EOF;

header: greetings companyInfo NEWLINE+ introHeader proposal NEWLINE+;
body: introBody NEWLINE+ ensurance NEWLINE+ ending NEWLINE+ managerName NEWLINE+ pageBreak NEWLINE+;
attachment: introAttachment;

// Header structure
greetings: ( 'Exmos. Senhores' | 'Dear,' | 'Dear Sirs,' ) NEWLINE;
companyInfo: companyName NEWLINE companyAddress NEWLINE companyCode NEWLINE;
companyName: NAME+;
companyAddress: STREET;
companyCode: COMPANYCODE;

introHeader: ('Referência ' | 'Reference ') REFINFO NEWLINE;
proposal: ('Proposta de Show' | 'Show Proposal') NEWLINE;

// Body content
introBody:
    'A Shodrone tem o prazer de submeter à V/ apreciação uma proposta para execução de um show aéreo com drones, conforme descrição abaixo. ' NEWLINE
    'A Shodrone é uma empresa que dá prioridade à segurança, pelo que usa a mais avançada tecnologia de IA para apoiar o desenvolvimento dos seus shows, sendo que todos os shows são prévia e cuidadosamente testados/simulados com a tecnologia AI-Test© antes de serem apresentados ao cliente. No link '
    URL
    ' encontra-se um vídeo com a simulação do show proposto.';

ensurance:
    'Com a aplicação do AI-Test©, um exclusivo da Shodrone, temos a confiança de oferecer um seguro de responsabilidade civil no valor de ' ENSURANCEPRICE ' para o show. Os dados detalhados do show são apresentados em anexo.';

ending:
    'Estando certos que seremos alvo da V/ preferência.'
    NEWLINE+
    'Subscrevemo-nos ao dispor.'
    NEWLINE+
    'Melhores cumprimentos,';

managerName: NAME
    NEWLINE
    'CRM Manager';

pageBreak: '[page break]';

introAttachment: 'Anexo - Detalhes do Show ' PROPOSALNUMBER NEWLINE
                'Local de realização – ' COORDINATES NEWLINE
                'Data – ' DATE
                'Hora - ' TIME
                'Duração - ' DURATION;

// Lexer rules
COORDINATES: ;
URL: 'www.' (LETTER | DIGIT | [-./])+;
NAME: LETTER+ (WS LETTER+)*;
LETTER: [A-Za-zÀ-ÿ];
DIGIT: [0-9];
ENSURANCEPRICE: [0-9]+ [.,] [0-9][0-9] [$€];

STREET: (LETTER | DIGIT | [º-])+ (WS (LETTER | DIGIT | [,º-])+)* CITY;
CITY: LETTER+ (WS LETTER+)*;

REFINFO: PROPOSALNUMBER WS? '/' WS? DATE;
PROPOSALNUMBER: DIGIT+;

COMPANYCODE: ([0-9]|[A-Z])+;
DATE: DIGIT DIGIT '/' DIGIT DIGIT '/' DIGIT DIGIT DIGIT DIGIT;
TIME: DIGIT DIGIT ':' DIGIT DIGIT;
DURATION: DIGIT+;

WS: [ \t]+ -> skip;
NEWLINE: '\r'? '\n';