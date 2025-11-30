FlowChart


<img width="794" height="1251" alt="GameStore" src="https://github.com/user-attachments/assets/5cea157d-9e70-4c8d-95d8-fb001c9b41ee" />






Class Diagram




<img width="602" height="332" alt="GameClases" src="https://github.com/user-attachments/assets/809ff60f-a8e5-4569-861a-4d92da0436e1" />








Pseudocode



START

    DISPLAY “=== VIDEO GAME STORE ===”
    DISPLAY “1. Digital purchase”
    DISPLAY “2. Physical purchase”
    ASK for option

    IF option == 1 THEN
    CALL digitalPurchaseProcess()
ELSE IF option == 2 THEN
    CALL physicalPurchaseProcess()
ELSE
    DISPLAY “Invalid option”
    END
END IF

END



PROCESS digitalPurchaseProcess()

    DISPLAY “=== DIGITAL CATALOG ===”
    DISPLAY “1. Hollow Knight”
    DISPLAY “2. Stardew Valley”
    DISPLAY “3. Minecraft Java Edition”
    ASK gameOption

    ACCORDING TO gameOption DO
        1: game = “Hollow Knight”
        2: game = “Stardew Valley”
        3: game = “Minecraft Java Edition”
        else: game = “Unknown”
    END ACCORDING TO

    ASK for email

    // Generate license
    LICENSE = emptyString
    FOR i = 1 TO 15 DO
        add a random character (A-Z or 0-9) to LICENSE
    END FOR

    DISPLAY “Processing digital purchase...”
    DISPLAY “Generating license...”
    DISPLAY “Sending email to ” + email

    DISPLAY “=== EMAIL SIMULATION ===”
    DISPLAY “To: ” + email
    DISPLAY “Subject: Your purchase of ” + game
    DISPLAY “Content: Thank you for your purchase”
    DISPLAY “Your license: LIC-” + LICENSE

END PROCESS


PROCESS physicalPurchaseProcess()

    inventory = 10

    DISPLAY “=== PHYSICAL CATALOG ===”
    DISPLAY “1. God of War”
    DISPLAY “2. Elden Ring”
    DISPLAY “3. Zelda Breath of the Wild”
    ASK gameOption

    ACCORDING TO gameOption DO
        1: game = “God of War”
        2: game = “Elden Ring”
        3: game = “Zelda Breath of the Wild”
        else: game = “Unknown”
    END ACCORDING TO

    IF inventory == 0 THEN
        DISPLAY “No inventory available”
        END PROCESS
    END IF

    inventory = inventory - 1
    DISPLAY “Inventory updated. Remaining: ” + inventory

    ASK address

    DISPLAY “Shipping zone:”
    DISPLAY “1. Within Medellín”
    DISPLAY “2. Outside Medellín (Colombia)”
    DISPLAY “3. Outside Colombia”
    ASK for zone

    ACCORDING TO zone DO
        1: shippingCost = 5000
        2: shippingCost = 15000
        3: shippingCost = 50000
        other: shippingCost = 0
END ACCORDING TO

SHOW “Processing physical purchase...”
SHOW “Packing ” + game
SHOW “Sending to: ” + address
SHOW “Shipping cost: $” + shippingCost

END PROCESS
PROCESS physicalPurchaseProcess()

    inventory = 10

    DISPLAY “=== PHYSICAL CATALOG ===”
    DISPLAY “1. God of War”
    DISPLAY “2. Elden Ring”
    DISPLAY “3. Zelda Breath of the Wild”
    ASK gameOption

    ACCORDING TO gameOption DO
        1: game = “God of War”
        2: game = “Elden Ring”
        3: game = “Zelda Breath of the Wild”
        else: game = “Unknown”
    END ACCORDING TO

    IF inventory == 0 THEN
        DISPLAY “No inventory available”
        END PROCESS
    END IF

    inventory = inventory - 1
    DISPLAY “Inventory updated. Remaining: ” + inventory

    ASK address

    DISPLAY “Shipping zone:”
    DISPLAY “1. Within Medellín”
    DISPLAY “2. Outside Medellín (Colombia)”
    DISPLAY “3. Outside Colombia”
    ASK for zone

    ACCORDING TO zone DO
        1: shippingCost = 5000
        2: shippingCost = 15000
        3: shippingCost = 50000
        other: shippingCost = 0
END ACCORDING TO

SHOW “Processing physical purchase...”
SHOW “Packing ” + game
SHOW “Sending to: ” + address
SHOW “Shipping cost: $” + shippingCost

END PROCESS
