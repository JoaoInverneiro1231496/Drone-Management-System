grammar ProposalTemplate;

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

// --- Lexer Tokens ---

// Greetings
GREETINGS: 'Exmos. Senhores' | 'Dear,' | 'Dear Sirs,';

// Company info
CUSTOMER_REPRESENTATIVE_NAME: '[Customer Representative Name]';
COMPANY_NAME: '[Company name]' | '[Company Name]';
ADDRESS: '[Address with postal code and country]';
VAT_NUMBER: '[VAT Number]';

// Header
REFERENCE: 'Referência ' | 'Reference ';
PROPOSAL_NUMBER_DATE: '[proposal number] / [date]';
SHOW_PROPOSAL: 'Proposta de Show' | 'Show Proposal';

// Intro
INTRO: 'A Shodrone tem o prazer de submeter à V/ apreciação uma proposta para execução de um show aéreo com drones, conforme descrição abaixo.'
     | 'Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.'
     | ' is a VIP client and Shodrone is pleased to submit for your consideration a proposal for the execution of an aerial show with drones, as described below.';

BODY: 'A Shodrone é uma empresa que dá prioridade à segurança, pelo que usa a mais avançada tecnologia de IA para apoiar o desenvolvimento dos seus shows, sendo que todos os shows são prévia e cuidadosamente testados/simulados com a tecnologia AI-Test© antes de serem apresentados ao cliente. No link '
     | 'Shodrone is a company that prioritizes safety, which is why it uses the most advanced AI technology to support the development of its shows, with all shows being previously and carefully tested/simulated with AI-Test© technology before being presented to the client. In the link ';

LINK: '[link to show\'s simulation video]' | '[link to show video]';

VIDEO_TEXT: ' encontra-se um vídeo com a simulação do show proposto.'
           | ' there is a video with a simulation of the proposed show.';

// Ensurance
ENSURE: 'Com a aplicação do AI-Test©, um exclusivo da Shodrone, temos a confiança de oferecer um seguro de responsabilidade civil no valor de '
      | 'With the application of AI-Test©, a Shodrone exclusive, we are confident in offering liability insurance in the amount of ';

INSURANCE_AMOUNT: '[valor do seguro]' | '[insurance amount]';
SHOW_DETAILS: ' para o show. Os dados detalhados do show são apresentados em anexo.'
            | ' for the show. Detailed show data is presented in the attachment.';

// Ending
ENDING: 'Estando certos que seremos alvo da V/ preferência.'
       | 'Being certain that we will be the target of your preference.'
       | 'Looking forward to hearing from you soon.';

DISPOSAL: 'Subscrevemo-nos ao dispor.' | 'We subscribe at your disposal.';

REGARDS: 'Melhores cumprimentos,' | 'Best regards,';

// Manager
CRM_MANAGER_NAME: '[CRM Manager Name]';
CRM_MANAGER: 'CRM Manager';

// Page break
PAGE_BREAK: '[page break]';

// Attachment
ATTACHMENT: 'Anexo – Detalhes do Show ' | 'Attachment – Show Details ';
SHOW_PROPOSAL_NUMBER: '[show proposal number]';

LOCATION: 'Local de realização – ' | 'Location – ';
GPS_COORDINATES: '[GPS coordinates of the location]';

DATE: 'Data – ' | 'Date – ';
EVENT_DATE: '[date of the event]';

TIME: 'Hora – ' | 'Time – ';
EVENT_TIME: '[time of the event]';

DURATION: 'Duração – ' | 'Duration – ';
DURATION_VALUE: '[duration]';
TIME_UNIT: ' minutos' | ' minutes';

// Lists
DRONE_LIST: '#Lista de drones utilizados' | '#List of used drones';
DRONE_MODEL: '[model]';
DASH: ' – ';
DRONE_QUANTITY: '[quantity]';
UNIT: ' unidades.' | ' units.';
ELLIPSIS: '...';
FIGURE_LIST: '#Lista de figuras' | '#List of figures';
FIGURE_POSITION: '[position in show]';
FIGURE_NAME: '[figure name]';

// Utility
NEWLINE: '\r'? '\n';
WS: [ \t]+ -> skip;